package com.activitytracker.data.repository

import com.activitytracker.core.model.Category
import com.activitytracker.data.local.dao.CategoryDao
import com.activitytracker.data.mapper.toDomain
import com.activitytracker.data.mapper.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

interface CategoryRepository {
    fun observeAll(): Flow<List<Category>>
    suspend fun getById(id: String): Category?
    suspend fun upsert(category: Category)
}

@Singleton
class LocalCategoryRepository @Inject constructor(
    private val categoryDao: CategoryDao
) : CategoryRepository {
    override fun observeAll(): Flow<List<Category>> {
        return categoryDao.observeAll().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getById(id: String): Category? {
        return categoryDao.getById(id)?.toDomain()
    }

    override suspend fun upsert(category: Category) {
        categoryDao.upsert(category.toEntity())
    }
}
