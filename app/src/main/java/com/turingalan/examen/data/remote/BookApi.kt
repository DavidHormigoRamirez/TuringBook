package com.turingalan.examen.data.remote

import com.google.gson.annotations.SerializedName
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.Query

interface BookApi {


    @GET("/search.json")
    @Headers("Accept: application/json")
    suspend fun searchBooksByTitle(@Query("q") q:String):Response<SearchResponse>
}

data class SearchResponse(
    val docs: List<DocResponse>
)

data class DocResponse(
    val key:String,
    val title:String,
    @SerializedName("author_name") val authorName:List<String>?,
    @SerializedName("first_publish_year") val firstPublishYear:Int,
)



