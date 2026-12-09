package com.dignerdranch.anroid.gladishevak_02_03

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

/**
 * Адаптер списка контактов с поддержкой поиска по имени.
 */
class ContactAdapter(
    private val context: Context,
    private val contacts: List<Contact>
) : BaseAdapter() {

    private val filtered = ArrayList(contacts)

    override fun getCount(): Int = filtered.size

    override fun getItem(position: Int): Contact = filtered[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView
            ?: LayoutInflater.from(context).inflate(R.layout.item_contact, parent, false)

        val contact = getItem(position)

        val avatar = view.findViewById<ImageView>(R.id.ivAvatar)
        val badge = view.findViewById<TextView>(R.id.tvBadge)
        val name = view.findViewById<TextView>(R.id.tvName)
        val message = view.findViewById<TextView>(R.id.tvMessage)

        name.text = contact.name
        message.text = contact.lastMessage

        applyAvatarColor(avatar, contact.avatarColor)

        if (contact.unread > 0) {
            badge.visibility = View.VISIBLE
            badge.text = contact.unread.toString()
        } else {
            badge.visibility = View.GONE
        }

        return view
    }

    fun filter(query: String) {
        val q = query.trim()
        filtered.clear()
        if (q.isEmpty()) {
            filtered.addAll(contacts)
        } else {
            filtered.addAll(contacts.filter { it.name.contains(q, ignoreCase = true) })
        }
        notifyDataSetChanged()
    }

    private fun applyAvatarColor(imageView: ImageView, color: Int) {
        val background = GradientDrawable().apply {
            shape = GradientDrawable.OVAL
            setColor(color)
        }
        imageView.background = background
    }

    companion object {
        fun defaultContacts(): List<Contact> = listOf(
            Contact("John Joshua", "Thanks for your service", 1, Color.parseColor("#6D8B3F")),
            Contact("Chinonso James", "Alright, I will be waiting", 0, Color.parseColor("#7C8B91")),
            Contact("Raph Ron", "Thanks for your service", 5, Color.parseColor("#5D6D7E")),
            Contact("Joy Ezekiel", "Thanks for your service", 0, Color.parseColor("#B07A4A")),
            Contact("Joy Ezekiel", "Thanks for your service", 1, Color.parseColor("#7D5A50"))
        )
    }
}
