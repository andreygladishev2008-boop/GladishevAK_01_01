package com.dignerdranch.anroid.gladishevak_02_03

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ListView
import androidx.activity.OnBackPressedCallback
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment

/**
 * Экран 2 — «Chats»: поиск и список контактов.
 * При нажатии на контакт его данные передаются на третий экран.
 */
class ChatsFragment : Fragment(R.layout.fragment_chats) {

    private lateinit var adapter: ContactAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val listView = view.findViewById<ListView>(R.id.lvContacts)
        val etSearch = view.findViewById<EditText>(R.id.etSearch)
        val btnBack = view.findViewById<View>(R.id.btnBack)

        adapter = ContactAdapter(requireContext(), ContactAdapter.defaultContacts())
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            openContact(adapter.getItem(position))
        }

        etSearch.doAfterTextChanged { text ->
            adapter.filter(text?.toString().orEmpty())
        }

        val goBackToLogin: () -> Unit = {
            parentFragmentManager.setFragmentResult(LoginFragment.REQUEST_RESET, Bundle.EMPTY)
            parentFragmentManager.popBackStack()
        }

        // Стрелка назад — возврат на пустой экран авторизации (Log in Empty).
        btnBack.setOnClickListener { goBackToLogin() }

        // Системная кнопка/жест "назад" — такое же поведение.
        requireActivity().onBackPressedDispatcher.addCallback(
            viewLifecycleOwner,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    goBackToLogin()
                }
            }
        )
    }

    private fun openContact(contact: Contact) {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, ChatDetailFragment.newInstance(contact))
            .addToBackStack(ChatDetailFragment.TAG)
            .commit()
    }
}
