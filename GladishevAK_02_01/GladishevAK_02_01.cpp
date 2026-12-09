// Вариант 7. Именованный семафор: одновременно работают не более 2 процессов.
#include <windows.h>
#include <clocale>
#include <cstdlib>
#include <iostream>
#include <string>

const wchar_t* SEM_NAME = L"Local\\GladishevSemaphore";
const int CHILD_COUNT = 4;
const unsigned long long LIMIT = 100000000ULL;

int Child(int number)
{
    HANDLE sem = OpenSemaphoreW(SYNCHRONIZE | SEMAPHORE_MODIFY_STATE, FALSE, SEM_NAME);
    if (!sem) return 1;

    std::cout << "Процесс " << number << " ждет семафор" << std::endl;
    WaitForSingleObject(sem, INFINITE);
    std::cout << "Процесс " << number << " начал вычисление" << std::endl;

    ULONGLONG start = GetTickCount64();
    volatile unsigned long long sum = 0;
    for (unsigned long long i = 1; i <= LIMIT; ++i) sum += i;
    std::cout << "Процесс " << number << ": сумма = " << sum
              << ", время = " << GetTickCount64() - start << " мс" << std::endl;

    ReleaseSemaphore(sem, 1, nullptr);
    CloseHandle(sem);
    return 0;
}

int wmain(int argc, wchar_t* argv[])
{
    setlocale(NULL, "Russian");
    SetConsoleOutputCP(1251);

    if (argc == 3 && std::wstring(argv[1]) == L"--child")
        return Child(_wtoi(argv[2]));

    HANDLE sem = CreateSemaphoreW(nullptr, 2, 2, SEM_NAME);
    if (!sem) return 1;

    wchar_t exe[MAX_PATH] = {};
    GetModuleFileNameW(nullptr, exe, MAX_PATH);

    HANDLE children[CHILD_COUNT] = {};
    for (int i = 1; i <= CHILD_COUNT; ++i) {
        std::wstring cmd = L"\"" + std::wstring(exe) + L"\" --child " + std::to_wstring(i);
        STARTUPINFOW si = { sizeof(si) };
        PROCESS_INFORMATION pi = {};

        if (!CreateProcessW(exe, &cmd[0], nullptr, nullptr, FALSE, 0,
                            nullptr, nullptr, &si, &pi))
            break;

        CloseHandle(pi.hThread);
        children[i - 1] = pi.hProcess;
        std::cout << "Запущен дочерний процесс " << i << std::endl;
    }

    WaitForMultipleObjects(CHILD_COUNT, children, TRUE, INFINITE);
    for (HANDLE h : children) CloseHandle(h);
    CloseHandle(sem);

    std::cout << "Все дочерние процессы завершены. Работа системы окончена." << std::endl;
    return 0;
}
