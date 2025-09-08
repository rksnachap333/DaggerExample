package me.amitshekhar.dagger.learning.di

import javax.inject.Scope

@Scope
@Retention(AnnotationRetention.BINARY)
annotation class ActivityScope

@Scope
@Retention(AnnotationRetention.BINARY)
annotation class FragmentScope

//@Scope
//@Retention (value = AnnotationRetention.BINARY)
//annotation class ApplicationScope