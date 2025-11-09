package com.pucetec2.products.repositories

import com.pucetec2.products.models.Product
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

@Repository
interface ProductRepository : CrudRepository<Product, Long> {
    fun findByName(name: String) : Product?
}