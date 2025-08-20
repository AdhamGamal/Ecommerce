package com.amg.ecommerce.domain.usecase.product

import com.amg.ecommerce.common.NetworkResponseState
import com.amg.ecommerce.domain.entity.product.DetailProductEntity
import com.amg.ecommerce.domain.repository.RemoteRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSingleProductUseCaseImpl @Inject constructor(
    private val repository: RemoteRepository,
) : GetSingleProductUseCase {
    override fun invoke(id: Int): Flow<NetworkResponseState<DetailProductEntity>> =
        repository.getSingleProductByIdFromApi(id)
}
