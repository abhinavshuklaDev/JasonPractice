package com.example.jasonpractice.Model

import kotlinx.serialization.Serializable

@Serializable
data class Screen(
    val bottomAppBar: List<BottomAppBar>? = null,
    val children: List<Children>? = null,
    val id: String? = null,
)

@Serializable
data class Children(
    val action: Action?=null,
    val height: String?=null,
    val src: String?=null,
    val text: String? = null,
    val type: String,
    val width: String?=null
)

@Serializable
data class Action(
    val screenId: String,
    val type: String
)

@Serializable
data class BottomAppBar(
    val action: Action,
    val icon: String,
    val label: String
)

