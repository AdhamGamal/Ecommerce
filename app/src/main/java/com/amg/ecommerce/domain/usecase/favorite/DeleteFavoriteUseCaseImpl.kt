package com.amg.ecommerce.domain.usecase.favorite

import com.amg.ecommerce.domain.entity.product.FavoriteProductEntity
import com.amg.ecommerce.domain.repository.LocalRepository
import javax.inject.Inject

class DeleteFavoriteUseCaseImpl @Inject constructor(
    private val repository: LocalRepository,
) : DeleteFavoriteUseCase {
    override suspend fun invoke(favoriteProductEntity: FavoriteProductEntity) {
        repository.deleteFavoriteProduct(favoriteProductEntity)
    }
}
