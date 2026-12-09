package com.dignerdranch.anroid.gladishevak_02_03

/**
 * Контакт из списка чатов. Информация об объекте передаётся на третий экран.
 */
data class Contact(
    val name: String,
    val lastMessage: String,
    val unread: Int,
    val avatarColor: Int
)
