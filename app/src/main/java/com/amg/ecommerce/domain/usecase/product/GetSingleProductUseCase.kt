package com.amg.ecommerce.domain.usecase.product

import com.amg.ecommerce.common.NetworkResponseState
import com.amg.ecommerce.domain.entity.product.DetailProductEntity
import kotlinx.coroutines.flow.Flow

interface GetSingleProductUseCase {
    operator fun invoke(id: Int): Flow<NetworkResponseState<DetailProductEntity>>
}
