package com.glazev.firstcomposeproject

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val HeaderColor = Color(0xFF6200EE)
private val StatusBarColor = Color(0xFF3700B3)
private val AvatarColor = Color(0xFFBDBDBD)

@Composable
fun ContactDetails(contact: Contact) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom))
    ) {
        Spacer(
            Modifier
                .fillMaxWidth()
                .background(StatusBarColor)
                .windowInsetsTopHeight(WindowInsets.statusBars)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(HeaderColor)
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = stringResource(R.string.app_name),
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ContactAvatar(contact)
            Spacer(Modifier.height(16.dp))
            Text(
                text = listOfNotNull(contact.name, contact.surname).joinToString(" "),
                color = Color.Black,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = contact.familyName,
                    color = Color.Black,
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center
                )
                if (contact.isFavorite) {
                    Icon(
                        painter = painterResource(android.R.drawable.star_big_on),
                        contentDescription = stringResource(R.string.favorite_contact),
                        modifier = Modifier.size(20.dp),
                        tint = Color.Unspecified
                    )
                }
            }

            Spacer(Modifier.height(48.dp))
            InfoRow(stringResource(R.string.phone), contact.phone)
            InfoRow(stringResource(R.string.address), contact.address)
            contact.email?.let { InfoRow(stringResource(R.string.email), it) }
        }
    }
}

@Composable
private fun ContactAvatar(contact: Contact) {
    val photo = contact.imageRes
    if (photo != null) {
        Image(
            painter = painterResource(photo),
            contentDescription = null,
            modifier = Modifier.size(width = 100.dp, height = 64.dp),
            contentScale = ContentScale.Crop
        )
    } else {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                painter = painterResource(R.drawable.circle),
                contentDescription = null,
                modifier = Modifier.size(56.dp),
                tint = AvatarColor
            )
            Text(
                text = (contact.name.take(1) + contact.familyName.take(1)).uppercase(),
                color = Color.Black,
                fontWeight = FontWeight.Medium,
                fontSize = 18.sp
            )
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.contact_detail_label, label),
            modifier = Modifier.weight(1f),
            color = Color.Black,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.End
        )
        Text(
            text = value,
            modifier = Modifier.weight(1f),
            color = Color.Black
        )
    }
}

internal val FavoriteSampleContact = Contact(
    name = "Илья",
    surname = "Сергеевич",
    familyName = "Ветров",
    isFavorite = true,
    phone = "+1 202 555 0146",
    address = "г. Примерск, ул. Садовая, д. 12",
    email = "iv@example.com"
)

@Preview(name = "Избранный контакт", widthDp = 393, heightDp = 720, showSystemUi = true)
@Composable
private fun FavoriteContactPreview() {
    MaterialTheme { ContactDetails(FavoriteSampleContact) }
}

@Preview(name = "Контакт с фотографией", widthDp = 393, heightDp = 720, showSystemUi = true)
@Composable
private fun ContactWithPhotoPreview() {
    MaterialTheme {
        ContactDetails(
            Contact(
                name = "Михаил",
                familyName = "Орлов",
                imageRes = R.drawable.contact_photo,
                phone = "+1 202 555 0173",
                address = "г. Примерск, ул. Полевая, д. 4"
            )
        )
    }
}
