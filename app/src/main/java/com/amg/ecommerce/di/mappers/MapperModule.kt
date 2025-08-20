package com.amg.ecommerce.di.mappers

import com.amg.ecommerce.domain.entity.product.DetailProductEntity
import com.amg.ecommerce.domain.entity.product.ProductEntity
import com.amg.ecommerce.domain.mapper.ProductBaseMapper
import com.amg.ecommerce.domain.mapper.ProductListMapper
import com.amg.ecommerce.data.dto.Product
import com.amg.ecommerce.data.mapper.ProductEntityMapper
import com.amg.ecommerce.data.mapper.SingleProductEntityMapper
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.scopes.ViewModelScoped

@Module
@InstallIn(ViewModelComponent::class)
abstract class MapperModule {

    @Binds
    @ViewModelScoped
    abstract fun bindAllProductsEntityMapper(productEntityMapper: ProductEntityMapper): ProductListMapper<Product, ProductEntity>

    @Binds
    @ViewModelScoped
    abstract fun bindSingleProductEntityMapper(singleProductEntityMapper: SingleProductEntityMapper): ProductBaseMapper<Product, DetailProductEntity>
}
