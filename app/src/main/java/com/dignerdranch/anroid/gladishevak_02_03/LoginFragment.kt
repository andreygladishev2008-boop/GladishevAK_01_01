package com.dignerdranch.anroid.gladishevak_02_03

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.Fragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * Экран 1 — окно регистрации/авторизации (Log in).
 * Логин и пароль сохраняются в SharedPreferences.
 */
class LoginFragment : Fragment(R.layout.fragment_login) {

    private lateinit var prefs: SharedPreferences

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        val etLogin = view.findViewById<android.widget.EditText>(R.id.etLogin)
        val etPassword = view.findViewById<android.widget.EditText>(R.id.etPassword)
        val btnLogin = view.findViewById<View>(R.id.btnLogin)
        val cbRemember = view.findViewById<android.widget.CheckBox>(R.id.cbRemember)
        val ivTogglePassword = view.findViewById<android.widget.ImageView>(R.id.ivTogglePassword)
        val tvForgotPassword = view.findViewById<View>(R.id.tvForgotPassword)

        // Возврат со второго экрана по стрелке "назад" — показываем пустую форму Log in (Empty).
        parentFragmentManager.setFragmentResultListener(
            REQUEST_RESET,
            viewLifecycleOwner
        ) { _, _ ->
            etLogin.setText("")
            etPassword.setText("")
        }

        // При повторном входе подставляем сохранённые логин и пароль.
        if (prefs.getBoolean(KEY_REMEMBER, true)) {
            prefs.getString(KEY_LOGIN, null)?.let { etLogin.setText(it) }
            prefs.getString(KEY_PASSWORD, null)?.let { etPassword.setText(it) }
        }

        ivTogglePassword.setOnClickListener {
            val visibleType = android.text.InputType.TYPE_CLASS_TEXT or
                android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            val isVisible = etPassword.inputType == visibleType
            if (isVisible) {
                etPassword.inputType =
                    android.text.InputType.TYPE_CLASS_TEXT or
                        android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
                ivTogglePassword.setImageResource(R.drawable.ic_visibility_off)
            } else {
                etPassword.inputType = visibleType
                ivTogglePassword.setImageResource(R.drawable.ic_visibility)
            }
            etPassword.setSelection(etPassword.text.length)
        }

        tvForgotPassword.setOnClickListener {
            Toast.makeText(requireContext(), R.string.forgot_password_toast, Toast.LENGTH_SHORT)
                .show()
        }

        btnLogin.setOnClickListener { attemptLogin(etLogin, etPassword, cbRemember) }

        val watcher: (android.text.Editable?) -> Unit = {
            btnLogin.alpha =
                if (etLogin.text.isNotBlank() && etPassword.text.isNotEmpty()) 1f else 0.85f
        }
        etLogin.doAfterTextChanged(watcher)
        etPassword.doAfterTextChanged(watcher)
        watcher(null)
    }

    private fun attemptLogin(
        etLogin: android.widget.EditText,
        etPassword: android.widget.EditText,
        cbRemember: android.widget.CheckBox
    ) {
        val login = etLogin.text.toString().trim()
        val password = etPassword.text.toString()

        // Проверка на пустоту: выдаём DialogAlert "Введите логин и пароль".
        if (login.isEmpty() || password.isEmpty()) {
            showDialog(getString(R.string.enter_login_password))
            return
        }

        val savedLogin = prefs.getString(KEY_LOGIN, null)
        val savedPassword = prefs.getString(KEY_PASSWORD, null)
        val isFirstLogin = savedLogin == null || savedPassword == null

        // Первый вход: логин/пароль не пустые и равны ects/ects2026.
        // Повторный вход: проверка по сохранённым в SharedPreferences значениям
        // (логин = ects, пароль = ects2026).
        val credentialsOk = if (isFirstLogin) {
            login == VALID_LOGIN && password == VALID_PASSWORD
        } else {
            login == savedLogin && password == savedPassword
        }

        if (!credentialsOk) {
            showDialog(getString(R.string.wrong_login_password))
            return
        }

        prefs.edit()
            .putString(KEY_LOGIN, login)
            .putString(KEY_PASSWORD, password)
            .putBoolean(KEY_REMEMBER, cbRemember.isChecked)
            .apply()

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, ChatsFragment())
            .addToBackStack(TAG_CHATS)
            .commit()
    }

    private fun showDialog(message: String) {
        MaterialAlertDialogBuilder(requireContext())
            .setMessage(message)
            .setPositiveButton(R.string.ok, null)
            .show()
    }

    companion object {
        const val PREFS_NAME = "chat_auth"
        const val KEY_LOGIN = "login"
        const val KEY_PASSWORD = "password"
        const val KEY_REMEMBER = "remember"
        const val TAG_CHATS = "chats"
        const val REQUEST_RESET = "reset_login"

        // Учётные данные по заданию.
        const val VALID_LOGIN = "ects"
        const val VALID_PASSWORD = "ects2026"
    }
}
