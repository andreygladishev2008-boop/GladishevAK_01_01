package com.dignerdranch.anroid.gladishevak_02_03

import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment

/**
 * Экран 3 — карточка выбранного контакта.
 * Данные приходят из второго экрана через arguments.
 */
class ChatDetailFragment : Fragment(R.layout.fragment_chat_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = requireArguments()
        val name = args.getString(ARG_NAME).orEmpty()
        val message = args.getString(ARG_MESSAGE).orEmpty()
        val unread = args.getInt(ARG_UNREAD)
        val color = args.getInt(ARG_COLOR)

        val tvTitle = view.findViewById<TextView>(R.id.tvTitle)
        val tvName = view.findViewById<TextView>(R.id.tvName)
        val tvLastMessage = view.findViewById<TextView>(R.id.tvLastMessage)
        val tvUnread = view.findViewById<TextView>(R.id.tvUnread)
        val ivAvatar = view.findViewById<ImageView>(R.id.ivAvatar)
        val btnBack = view.findViewById<View>(R.id.btnBack)

        tvTitle.text = name
        tvName.text = name
        tvLastMessage.text = message
        tvUnread.text = if (unread > 0) {
            resources.getQuantityString(R.plurals.unread_messages, unread, unread)
        } else {
            getString(R.string.no_unread_messages)
        }

        ivAvatar.background = GradientDrawable().apply {
            shape = GradientDrawable.OVAL
            setColor(color)
        }

        // Стрелка назад — возврат к списку контактов.
        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }

    companion object {
        const val TAG = "chat_detail"
        private const val ARG_NAME = "name"
        private const val ARG_MESSAGE = "message"
        private const val ARG_UNREAD = "unread"
        private const val ARG_COLOR = "color"

        fun newInstance(contact: Contact): ChatDetailFragment =
            ChatDetailFragment().apply {
                arguments = bundleOf(
                    ARG_NAME to contact.name,
                    ARG_MESSAGE to contact.lastMessage,
                    ARG_UNREAD to contact.unread,
                    ARG_COLOR to contact.avatarColor
                )
            }
    }
}
