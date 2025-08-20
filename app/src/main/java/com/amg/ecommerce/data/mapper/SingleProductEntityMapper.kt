package com.amg.ecommerce.data.mapper

import com.amg.ecommerce.domain.entity.product.DetailProductEntity
import com.amg.ecommerce.domain.mapper.ProductBaseMapper
import com.amg.ecommerce.data.dto.Product
import javax.inject.Inject

class SingleProductEntityMapper @Inject constructor() :
    ProductBaseMapper<Product, DetailProductEntity> {
    override fun map(input: Product): DetailProductEntity {
        return DetailProductEntity(
            id = input.id,
            title = input.title,
            description = input.description,
            price = input.price.toString(),
            imageUrl = input.images,
            rating = input.rating.toString(),
        )
    }
}
