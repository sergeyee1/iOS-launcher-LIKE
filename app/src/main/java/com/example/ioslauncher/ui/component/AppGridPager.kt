package com.example.ioslauncher.ui.component

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ioslauncher.model.AppInfo

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun AppGridPager(
    apps: List<AppInfo>,
    onAppClick: (String) -> Unit
) {
    // 4 columns per row, let's say 4-5 rows per page (~16-20 apps per page)
    val appsPerPage = 20
    val pages = apps.chunked(appsPerPage)
    val pageCount = maxOf(1, pages.size)
    val pagerState = rememberPagerState(pageCount = { pageCount })

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .padding(top = 48.dp, bottom = 120.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) { pageIndex ->
            val pageApps = if (pages.isNotEmpty() && pageIndex < pages.size) pages[pageIndex] else emptyList()
            
            // Grid layout: 4 columns
            val rows = pageApps.chunked(4)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                rows.forEach { rowApps ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        rowApps.forEach { app ->
                            AppIconItem(
                                app = app,
                                iconSize = 64.dp,
                                onClick = { onAppClick(app.packageName) }
                            )
                        }
                        // Fill empty spaces in row if less than 4 apps
                        repeat(4 - rowApps.size) {
                            Spacer(modifier = Modifier.width(80.dp))
                        }
                    }
                }
            }
        }

        // Page Indicator Dots
        if (pageCount > 1) {
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .wrapContentHeight()
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                repeat(pageCount) { iteration ->
                    val color = if (pagerState.currentPage == iteration) Color.White else Color.White.copy(alpha = 0.4f)
                    Box(
                        modifier = Modifier
                            .padding(4.dp)
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(color)
                    )
                }
            }
        }
    }
}
