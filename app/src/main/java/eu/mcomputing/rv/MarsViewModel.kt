package eu.mcomputing.rv

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import java.net.ConnectException

class MarsViewModel : ViewModel() {

    val items = MutableLiveData<List<MarsResponse>>()
    val error = MutableLiveData<String>("")


    fun loadMars(context: Context) {
        viewModelScope.launch {
            try {
                val response = WebApi.create(context).getProperties()
                if (response.isSuccessful) {
                    response.body()?.let {
                        items.postValue(it)
                        AppDatabase.getInstance(context).marsDao().insertMarsItems(it.map {
                            MarsItem(it.id,it.img_src,it.price, it.type)
                        })
                    }
                }else {
                    error.postValue("Load images failed. Try again later please.")
                }
            } catch (ex: ConnectException) {
                error.postValue("Off-line. Check internet connection.")
                ex.printStackTrace()

            } catch (ex: Exception) {
                error.postValue("Oops...Change failed. Try again later please.")
                ex.printStackTrace()
            }
        }
    }

    fun getDbItems(context: Context): LiveData<List<MarsItem>?> {
        return AppDatabase.getInstance(context).marsDao().getMarsItems()
    }

}