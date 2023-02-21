package bstu.lab15.downloadmanager.manager

import android.content.Context
import android.content.Intent
import bstu.lab15.downloadmanager.data_model.FileToDownload
import bstu.lab15.downloadmanager.service.DownloadService
import java.util.ArrayList

class DownloadManager() {
    // file path is folder path
    // file name must be given with extension

    companion object {
        var indexToDownload: Int = 0
        var listOfFilesToBeDownloaded: ArrayList<FileToDownload?>? = ArrayList()
        var isNotificationShowing = false
        // calling start service again doesnot create new instance if service is already running

        fun initDownload(context: Context, fileUrl: String, filePath: String, fileName: String) {
            val fileToDownload = FileToDownload()
            fileToDownload.url = fileUrl
            fileToDownload.filePath = filePath
            fileToDownload.fileName = fileName
            fileToDownload.isDownloaded = false
            listOfFilesToBeDownloaded?.add(fileToDownload)
            isNotificationShowing = listOfFilesToBeDownloaded?.size!! > 1
            val intent = Intent(context, DownloadService::class.java)
            context.startService(intent)
        }
    }
}