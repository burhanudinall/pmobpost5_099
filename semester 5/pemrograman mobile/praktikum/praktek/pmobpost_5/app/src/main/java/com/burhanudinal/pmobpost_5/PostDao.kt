package com.example.mysocialapp

import androidx.lifecycle.LiveData
import androidx.room.*


@Dao
interface PostDao {


    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPost(post: Post)

    @Update
    suspend fun updatePost(post: Post)

    @Delete
    suspend fun deletePost(post: Post)


    @Query("SELECT * FROM posts_table ORDER BY id DESC")
    fun getAllPosts(): LiveData<List<Post>>
}