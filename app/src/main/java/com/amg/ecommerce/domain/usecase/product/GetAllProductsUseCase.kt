package com.amg.ecommerce.domain.usecase.product

import com.amg.ecommerce.common.NetworkResponseState
import com.amg.ecommerce.domain.entity.product.ProductEntity
import kotlinx.coroutines.flow.Flow

interface GetAllProductsUseCase {
    operator fun invoke(): Flow<NetworkResponseState<List<ProductEntity>>>

    operator fun invoke(categoryName: String): Flow<NetworkResponseState<List<ProductEntity>>>
}
