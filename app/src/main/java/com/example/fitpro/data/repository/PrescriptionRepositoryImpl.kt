package com.example.fitpro.data.repository

//
//class PrescriptionRepositoryImpl(
//    private val apiService: ApiService
//) : PrescriptionRepository {
////
////    override suspend fun uploadPrescription(file: MultipartBody.Part): Flow<Resource<Prescription>> = flow {
////        try {
////            val response = apiService.uploadPrescription(file)
////            if (response.isSuccessful) {
////                val data = response.body()?.data
////                if (data != null) {
////                    emit(Resource.Success(data))
////                } else {
////                    emit(Resource.Error("Upload failed"))
////                }
////            } else {
////                emit(Resource.Error("Upload failed: ${response.code()}"))
////            }
////        } catch (e: CancellationException) {
////            throw e
////        } catch (e: Exception) {
////            emit(Resource.Error(e.message ?: "Unknown error"))
////        }
////    }
////
////    override suspend fun getPrescriptionStatus(prescriptionId: String): Flow<Resource<Prescription>> = flow {
////        try {
////            val response = apiService.getPrescriptionStatus(prescriptionId)
////            if (response.isSuccessful) {
////                val data = response.body()?.data
////                if (data != null) {
////                    emit(Resource.Success(data))
////                } else {
////                    emit(Resource.Error("Prescription not found"))
////                }
////            } else {
////                emit(Resource.Error("Failed to fetch status: ${response.code()}"))
////            }
////        } catch (e: CancellationException) {
////            throw e
////        } catch (e: Exception) {
////            emit(Resource.Error(e.message ?: "Unknown error"))
////        }
////    }
//}
