package com.amg.ecommerce.di.mappers

import com.amg.ecommerce.domain.entity.cart.UserCartEntity
import com.amg.ecommerce.domain.entity.product.DetailProductEntity
import com.amg.ecommerce.domain.entity.product.FavoriteProductEntity
import com.amg.ecommerce.domain.entity.product.ProductEntity
import com.amg.ecommerce.domain.entity.user.UserInformationEntity
import com.amg.ecommerce.domain.mapper.ProductBaseMapper
import com.amg.ecommerce.domain.mapper.ProductListMapper
import com.amg.ecommerce.ui.mapper.CartEntityToFavoriteEntityMapper
import com.amg.ecommerce.ui.mapper.CartEntityToUiMapper
import com.amg.ecommerce.ui.mapper.CartUiToEntityMapper
import com.amg.ecommerce.ui.mapper.DetailProductEntityToUiMapper
import com.amg.ecommerce.ui.mapper.FavoriteEntityToUiMapper
import com.amg.ecommerce.ui.mapper.FavoriteUiToEntityMapper
import com.amg.ecommerce.ui.mapper.ProductEntityToUiMapper
import com.amg.ecommerce.ui.mapper.UserInfoEntityToUiDataMapper
import com.amg.ecommerce.ui.mapper.UserInfoUiDataToEntityMapper
import com.amg.ecommerce.ui.uiData.DetailProductUiData
import com.amg.ecommerce.ui.uiData.FavoriteUiData
import com.amg.ecommerce.ui.uiData.ProductUiData
import com.amg.ecommerce.ui.uiData.UserCartUiData
import com.amg.ecommerce.ui.uiData.UserInformationUiData
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
abstract class UiMapperModule {
    @Binds
    @ViewModelScoped
    abstract fun bindHomeProductUiMapper(productUiDataMapper: ProductEntityToUiMapper): ProductListMapper<ProductEntity, ProductUiData>

    @Binds
    @ViewModelScoped
    abstract fun bindDetailProductUiMapper(productUiDataMapper: DetailProductEntityToUiMapper): ProductBaseMapper<DetailProductEntity, DetailProductUiData>

    @Binds
    @ViewModelScoped
    abstract fun bindCartUiMapper(cartUiDataMapper: CartEntityToUiMapper): ProductListMapper<UserCartEntity, UserCartUiData>

    @Binds
    @ViewModelScoped
    abstract fun bindSingleCartUiMapper(singleCartUiDataMapper: CartUiToEntityMapper): ProductBaseMapper<UserCartUiData, UserCartEntity>

    @Binds
    @ViewModelScoped
    abstract fun bindUserInfoEntityToUiDataMapper(userInformationUiDataMapper: UserInfoEntityToUiDataMapper): ProductBaseMapper<UserInformationEntity, UserInformationUiData>

    @Binds
    @ViewModelScoped
    abstract fun bindUserInfoUiDataToEntityMapper(userInformationEntityMapperToUi: UserInfoUiDataToEntityMapper): ProductBaseMapper<UserInformationUiData, UserInformationEntity>

    @Binds
    @ViewModelScoped
    abstract fun bindFavoriteItemUiMapper(favoriteEntityToUiMapper: FavoriteEntityToUiMapper): ProductListMapper<FavoriteProductEntity, FavoriteUiData>

    @Binds
    @ViewModelScoped
    abstract fun bindSingleFavoriteItemUiMapper(favoriteUiToEntityMapper: FavoriteUiToEntityMapper): ProductBaseMapper<FavoriteUiData, FavoriteProductEntity>

    @Binds
    @ViewModelScoped
    abstract fun bindSingleCartToFavoriteEntityMapper(cartEntityToFavoriteEntityMapper: CartEntityToFavoriteEntityMapper): ProductBaseMapper<UserCartEntity, FavoriteProductEntity>
}
