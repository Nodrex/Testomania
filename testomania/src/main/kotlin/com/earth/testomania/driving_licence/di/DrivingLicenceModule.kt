package com.earth.testomania.driving_licence.di

import com.earth.testomania.driving_licence.data.DrivingLicenceRepoImpl
import com.earth.testomania.driving_licence.domain.DrivingLicenceRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class DrivingLicenceModule {

    @Binds
    abstract fun bindRepo(impl: DrivingLicenceRepoImpl): DrivingLicenceRepo
}
