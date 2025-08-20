package com.amg.ecommerce.domain.usecase.cart // ktlint-disable package-name

import com.amg.ecommerce.domain.entity.cart.UserCartEntity

interface UpdateCartUseCase {
    suspend operator fun invoke(userCartEntity: UserCartEntity)
}
