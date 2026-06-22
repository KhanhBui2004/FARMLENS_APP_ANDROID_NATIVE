package com.project.famlens.ui.theme.auth

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.project.famlens.R
import com.project.famlens.ui.component.Background
import com.project.famlens.ui.component.CustomButton

data class PreviewImage(
    val title: String,
    @DrawableRes val imageRes: Int
)

@Composable
fun WelcomeScreen (
    onLoginClick: () -> Unit,
    onRegisterClick: () -> Unit,
){
    val previewImage = listOf(
        PreviewImage("Google Maps", R.drawable.image),
        PreviewImage("Ảnh vệ tinh", R.drawable.landcover),
        PreviewImage("Kết quả phân đoạn", R.drawable.segmentation),
    )

    Background {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 22.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Color(0xFF3F8E5A).copy(alpha = 0.12f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Public,
                        contentDescription = null,
                        tint = Color(0xFF3F8E5A),
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "FarmLens",
                    color = Color(0xFF3F8E5A),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(30.dp))
                    .background(Color(0xFF3F8E5A).copy(alpha = 0.10f))
                    .padding(horizontal = 14.dp, vertical = 7.dp)
            ) {
                Text(
                    text = "PLATFORM PHÂN TÍCH ẢNH VỆ TINH",
                    color = Color(0xFF3F8E5A),
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Phân tích lớp phủ đất từ ảnh vệ tinh",
                color = Color(0xFF143D2A),
                fontSize = 34.sp,
                fontWeight = FontWeight.ExtraBold,
                lineHeight = 39.sp
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Phát hiện nông nghiệp, rừng, đô thị, nước và các loại lớp phủ đất bằng cách sử dụng ảnh vệ tinh và phân đoạn AI",
                color = Color.Black.copy(alpha = 0.62f),
                fontSize = 16.sp,
                lineHeight = 24.sp,
            )

            Spacer(modifier = Modifier.height(30.dp))

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                previewImage.forEach { item ->
                    PreviewImageCard(item = item)
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                FeatureCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Outlined.Map,
                    title = "Ảnh vệ tinh",
                    subtitle = "Phân loại lớp phủ đất"
                )

                FeatureCard(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Outlined.Analytics,
                    title = "Thống kê",
                    subtitle = "Xem thống kê khu vực"
                )
            }

            Spacer(modifier = Modifier.height(34.dp))

            Row(
              horizontalArrangement = Arrangement.spacedBy(14.dp)
            ){
                Box(modifier = Modifier.weight(1f)){
                    CustomButton(
                        text = "Đăng nhập",
                        onClick = onLoginClick
                    )
                }

                OutlinedButton(
                    onClick = onRegisterClick,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color(0xFF3F8E5A)
                    )
                ) {
                    Text(text = "Đăng ký")
                }
            }
        }
    }
}

@Composable
private fun PreviewImageCard(
    item: PreviewImage
) {
    Box(
        modifier = Modifier
            .width(260.dp)
            .height(230.dp)
            .clip(RoundedCornerShape(24.dp))
    ) {
        Image(
            painter = painterResource(id = item.imageRes),
            contentDescription = item.title,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.55f)
                        )
                    )
                )
        )

        Text(
            text = item.title,
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        )
    }
}

@Composable
private fun FeatureCard(
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White.copy(alpha = 0.86f))
            .padding(16.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF3F8E5A)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = title,
            color = Color(0xFF143D2A),
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = subtitle,
            color = Color.Black.copy(alpha = 0.55f),
            fontSize = 13.sp,
            lineHeight = 18.sp
        )
    }
}
