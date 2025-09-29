package com.example.training

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.training.ui.theme.TrainingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(
                modifier = Modifier.fillMaxSize()
            ) {
                MyApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyApp() {
    val list = remember {
        mutableStateListOf(
            "Subscribe",
            "Like",
            "Share",
            "Comment",
            "MkDeveloper"
        )
    }
    LazyColumn(state  = rememberLazyListState()
        ,contentPadding = PaddingValues(10.dp),
        modifier = Modifier.fillMaxSize()) {
//        items(list.size){index->
        itemsIndexed(items = list, key={_,listItem->
            listItem.hashCode()
        }){index,item->
            val state = rememberSwipeToDismissBoxState(
                confirmValueChange = {
                    if(it == SwipeToDismissBoxValue.EndToStart){
//                        list.removeAt(index)
                        list.remove(item)
                    }
                    true
                }
            )

            SwipeToDismissBox(state = state,
                backgroundContent = {
                    val color = when(state.dismissDirection){
                        SwipeToDismissBoxValue.StartToEnd-> Color.Green
                        SwipeToDismissBoxValue.EndToStart-> Color.Red
                        null-> Color.Transparent
                        else -> {
                            Color.Transparent
                        }
                    }
                    Box(modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp,vertical = 6.dp)
                        .background(color)){
                        Icon(imageVector = Icons.Default.Delete, contentDescription = "delete",
                            modifier = Modifier.align(Alignment.CenterEnd))
                        Icon(imageVector = Icons.Default.Edit, contentDescription = "edit",
                            modifier = Modifier.align(Alignment.CenterStart))
                    }
                },
                content = {
                    ItemUi(list = list, itemIndex = index)
                }
            )
        }
    }
}

@Composable
fun ItemUi(modifier : Modifier = Modifier,list: List<String>, itemIndex: Int) {
    Card(
        modifier = Modifier.padding(horizontal = 20.dp,vertical = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            contentAlignment = Alignment.Center
        ){
            Text(text = list[itemIndex], fontSize = 32.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {

}