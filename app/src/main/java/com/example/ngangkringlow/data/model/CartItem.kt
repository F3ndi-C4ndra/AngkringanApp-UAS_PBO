package com.example.ngangkringlow.data.model

import com.example.ngangkringlow.data.entity.MenuEntity

data class CartItem(
    val menu: MenuEntity,
    var qty: Int
) {
    fun subtotal(): Int = menu.harga * qty
}
