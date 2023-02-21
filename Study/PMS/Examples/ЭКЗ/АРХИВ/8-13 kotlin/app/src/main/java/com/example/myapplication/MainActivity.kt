package com.example.myapplication

import android.os.Bundle
import android.view.ContextMenu
import android.view.ContextMenu.ContextMenuInfo
import android.view.MenuItem
import android.view.View
import android.widget.AdapterView.AdapterContextMenuInfo
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.android.synthetic.main.activity_main.*


class MainActivity : AppCompatActivity() {

    private var arrayOfNames = ArrayList<String>().apply {
        add("Иван")
        add("Марья")
        add("Петр")
        add("Антон")
        add("Даша")
        add("Борис")
        add("Костя")
        add("Игорь")
        add("Анна")
        add("Денис")
        add("Андрей")
    }
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item, arrayOfNames
        )
        listView.adapter = adapter
        registerForContextMenu(listView)
    }

    override fun onCreateContextMenu(
        menu: ContextMenu,
        v: View?,
        menuInfo: ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        val inflater = menuInflater
        inflater.inflate(R.menu.context_menu, menu)
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        val info = item.menuInfo as AdapterContextMenuInfo

        when (item.itemId) {
            R.id.delete -> {
                arrayOfNames.removeAt(info.position)
                adapter.notifyDataSetChanged()
            }
            R.id.edit -> {
                edtEdit.visibility = View.VISIBLE
                btnOk.visibility = View.VISIBLE
                listView.visibility = View.GONE
                btnOk.setOnClickListener {
                    arrayOfNames.removeAt(info.position)
                    arrayOfNames.add(info.position, edtEdit.text.toString())
                    adapter.notifyDataSetChanged()
                    btnOk.visibility = View.GONE
                    edtEdit.visibility = View.GONE
                    listView.visibility = View.VISIBLE
                }
            }
            else -> {
                return false
            }
        }
        return true
    }
}
