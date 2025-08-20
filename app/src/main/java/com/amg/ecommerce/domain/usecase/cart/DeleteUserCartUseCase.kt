package com.amg.ecommerce.domain.usecase.cart

import com.amg.ecommerce.domain.entity.cart.UserCartEntity

interface DeleteUserCartUseCase {
    suspend operator fun invoke(userCartEntity: UserCartEntity)
}
