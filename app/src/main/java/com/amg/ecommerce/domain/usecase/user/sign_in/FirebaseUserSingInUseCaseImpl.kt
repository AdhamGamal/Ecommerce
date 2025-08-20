package com.amg.ecommerce.domain.usecase.user.sign_in

import com.amg.ecommerce.domain.entity.user.FirebaseSignInUserEntity
import com.amg.ecommerce.domain.entity.user.UserInformationEntity
import com.amg.ecommerce.domain.repository.FirebaseRepository
import javax.inject.Inject

class FirebaseUserSingInUseCaseImpl @Inject constructor(
    private val firebaseRepository: FirebaseRepository
): FirebaseUserSingInUseCase {
    override fun invoke(user: FirebaseSignInUserEntity, onSuccess: (UserInformationEntity) -> Unit, onFailure: (String) -> Unit) {
        firebaseRepository.signInWithFirebase(user, onSuccess, onFailure)
    }
}