package com.amg.ecommerce.domain.usecase.cart.badge

import com.amg.ecommerce.common.NetworkResponseState
import kotlinx.coroutines.flow.Flow

interface UserCartBadgeUseCase {
    suspend operator fun invoke(userId: String): Flow<NetworkResponseState<Int>>
}