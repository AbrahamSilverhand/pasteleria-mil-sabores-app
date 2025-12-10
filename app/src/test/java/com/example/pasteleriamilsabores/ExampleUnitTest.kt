package com.example.pasteleriamilsabores.viewmodel

import com.example.pasteleriamilsabores.data.model.Producto
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CartViewModelTest {

    private fun crearProductoDummy(
        codigo: String = "P001",
        precio: Int = 5000
    ): Producto {
        return Producto(
            codigo = codigo,
            categoria = "Torta",
            nombre = "Torta de chocolate",
            precio = precio,
            descripcion = "Rica torta",
            tipo = "Grande",
            forma = null,
            img = "torta_chocolate"
        )
    }

    @Test
    fun `agregarProducto agrega un item al carrito`() {
        val vm = CartViewModel()
        val producto = crearProductoDummy()

        vm.agregarProducto(producto)

        assertEquals(1, vm.items.size)
        assertEquals("P001", vm.items[0].producto.codigo)
        assertEquals(1, vm.items[0].cantidad)
        assertEquals(5000, vm.total)
    }

    @Test
    fun `agregarProducto dos veces aumenta cantidad y total`() {
        val vm = CartViewModel()
        val producto = crearProductoDummy(precio = 3000)

        vm.agregarProducto(producto)
        vm.agregarProducto(producto)

        assertEquals(1, vm.items.size)
        assertEquals(2, vm.items[0].cantidad)
        assertEquals(6000, vm.total)
    }

    @Test
    fun `limpiar deja el carrito vacío y total en cero`() {
        val vm = CartViewModel()
        val producto = crearProductoDummy()

        vm.agregarProducto(producto)
        vm.limpiar()

        assertTrue(vm.items.isEmpty())
        assertEquals(0, vm.total)
    }
}
