package com.amg.ecommerce.domain.usecase.user.sign_in

import com.amg.ecommerce.domain.entity.user.FirebaseSignInUserEntity
import com.amg.ecommerce.domain.entity.user.UserInformationEntity

interface FirebaseUserSingInUseCase {
    operator fun invoke(
        user: FirebaseSignInUserEntity,
        onSuccess: (UserInformationEntity) -> Unit,
        onFailure: (String) -> Unit
    )
}