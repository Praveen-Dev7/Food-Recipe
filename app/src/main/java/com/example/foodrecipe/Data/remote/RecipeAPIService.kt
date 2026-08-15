package com.example.foodrecipe.Data.remote

import com.example.foodrecipe.Data.remote.Dto.AddRecipeRequest
import com.example.foodrecipe.Data.remote.Dto.RecipeDTO
import com.example.foodrecipe.Data.remote.Dto.RecipeResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class RecipeAPIService(private val client : HttpClient) {

    // sever se saari recipes get karne ke liye
    suspend fun getAllRecipes(): RecipeResponse {
        return client.get(urlString = "${KtorClient.BASE_URL}recipes").body()
    }

    // Id ke through vus item ko fetch karne ke liye
     suspend fun getRecipeByID(id: Int): RecipeDTO{
         return client.get(urlString = "${KtorClient.BASE_URL}recipes/$id").body()
     }

    // recipes ko add karne ke liye addrecipe fun
    // post - server pe data bhejna hota he to
    suspend fun addRecipe(request: AddRecipeRequest){
        client.post("${KtorClient.BASE_URL}recipes/add"){
            contentType(ContentType.Application.Json) // sever ko batane ke liye konsa datatype hai
            setBody(request)  // Json format me convert kar dega
        }
    }
}