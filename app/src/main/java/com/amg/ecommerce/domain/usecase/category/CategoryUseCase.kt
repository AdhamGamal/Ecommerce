package com.amg.ecommerce.domain.usecase.category

import com.amg.ecommerce.common.NetworkResponseState
import kotlinx.coroutines.flow.Flow

interface CategoryUseCase {
    operator fun invoke(): Flow<NetworkResponseState<List<String>>>
}
