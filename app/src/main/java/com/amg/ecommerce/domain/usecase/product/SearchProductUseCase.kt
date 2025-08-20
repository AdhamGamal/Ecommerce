package com.amg.ecommerce.domain.usecase.product

import com.amg.ecommerce.common.NetworkResponseState
import com.amg.ecommerce.domain.entity.product.ProductEntity
import kotlinx.coroutines.flow.Flow

interface SearchProductUseCase {
    operator fun invoke(query: String): Flow<NetworkResponseState<List<ProductEntity>>>
}
