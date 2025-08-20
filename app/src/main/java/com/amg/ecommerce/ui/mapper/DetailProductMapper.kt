package com.amg.ecommerce.ui.mapper // ktlint-disable filename

import com.amg.ecommerce.domain.entity.product.DetailProductEntity
import com.amg.ecommerce.domain.mapper.ProductBaseMapper
import com.amg.ecommerce.ui.uiData.DetailProductUiData
import javax.inject.Inject

class DetailProductEntityToUiMapper @Inject constructor() :
    ProductBaseMapper<DetailProductEntity, DetailProductUiData> {
    override fun map(input: DetailProductEntity): DetailProductUiData {
        return DetailProductUiData(
            productId = input.id,
            title = input.title,
            description = input.description,
            price = input.price,
            imageUrl = input.imageUrl,
            rating = input.rating,
        )
    }
}
