package com.amg.ecommerce.domain.usecase.favorite

import com.amg.ecommerce.domain.entity.product.FavoriteProductEntity

interface DeleteFavoriteUseCase {
    suspend operator fun invoke(favoriteProductEntity: FavoriteProductEntity)
}