package net.taptappun.taku.kobayashi.extendfilemanager

import android.app.Activity
import android.os.Environment
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.Button
import android.widget.TextView
import com.google.android.gms.nearby.connection.DiscoveredEndpointInfo
import java.io.File

class FileListAdapter(private val activity: Activity) : BaseAdapter() {
    private val fileList = mutableListOf<File>()

    init {
        val root = Environment.getExternalStorageDirectory()
        resetLoadFileList(root)
    }

    fun resetLoadFileList(rootDirectory: File) {
        fileList.clear()
        fileList.addAll(rootDirectory.listFiles())
    }

    override fun getCount(): Int {
        return fileList.size;
    }

    override fun getItem(position: Int): Any {
        return fileList[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var mainConvertView = convertView
        if (mainConvertView == null) {
            mainConvertView = activity.layoutInflater.inflate(R.layout.filelist_cell, null)
        }
        return mainConvertView
    }
}