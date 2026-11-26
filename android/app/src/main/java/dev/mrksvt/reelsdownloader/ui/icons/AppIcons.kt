package dev.mrksvt.reelsdownloader.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.unit.dp

/**
 * Ikon Material yang dipakai aplikasi ini, didefinisikan sebagai vektor lokal.
 *
 * Sengaja TIDAK memakai `material-icons-extended`: artefak itu membawa sekitar
 * 21.000 kelas ikon yang semuanya ikut masuk ke APK debug (tidak ada penyusutan
 * di build debug). Dexnya membengkak ~30 MB sehingga proses verifikasi/dexopt
 * saat instalasi berjalan sangat lama dan installer terlihat hang.
 *
 * Data path diambil apa adanya dari Material Icons resmi (Apache-2.0).
 */
object AppIcons {

    val Cancel: ImageVector by lazy {
        icon(
            name = "Cancel",
            pathData =
            "M12 2C6.47 2 2 6.47 2 12s4.47 10 10 10 10-4.47 10-10S17.53 2 12 2zm5 13.59L15.59 17 12 " +
            "13.41 8.41 17 7 15.59 10.59 12 7 8.41 8.41 7 12 10.59 15.59 7 17 8.41 13.41 12 17 15.59z",
        )
    }

    val CheckCircle: ImageVector by lazy {
        icon(
            name = "CheckCircle",
            pathData =
            "M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm-2 15-5-5 " +
            "1.41-1.41L10 14.17l7.59-7.59L19 8l-9 9z",
        )
    }

    val ContentPaste: ImageVector by lazy {
        icon(
            name = "ContentPaste",
            pathData =
            "M19 2h-4.18C14.4.84 13.3 0 12 0c-1.3 0-2.4.84-2.82 2H5c-1.1 0-2 .9-2 2v16c0 1.1.9 2 2 " +
            "2h14c1.1 0 2-.9 2-2V4c0-1.1-.9-2-2-2zm-7 0c.55 0 1 .45 1 1s-.45 1-1 1-1-.45-1-1 .45-1 " +
            "1-1zm7 18H5V4h2v3h10V4h2v16z",
        )
    }

    val ContentCopy: ImageVector by lazy {
        icon(
            name = "ContentCopy",
            pathData =
            "M16 1H4c-1.1 0-2 .9-2 2v14h2V3h12V1zm3 4H8c-1.1 0-2 .9-2 2v14c0 1.1.9 2 2 2h11c1.1 0 " +
            "2-.9 2-2V7c0-1.1-.9-2-2-2zm0 16H8V7h11v14z",
        )
    }

    val Delete: ImageVector by lazy {
        icon(
            name = "Delete",
            pathData =
            "M6 19c0 1.1.9 2 2 2h8c1.1 0 2-.9 2-2V7H6v12zM19 4h-3.5l-1-1h-5l-1 1H5v2h14V4z",
        )
    }

    val DeleteSweep: ImageVector by lazy {
        icon(
            name = "DeleteSweep",
            pathData =
            "M15 16h4v2h-4zm0-8h7v2h-7zm0 4h6v2h-6zM3 18c0 1.1.9 2 2 2h6c1.1 0 2-.9 2-2V8H3v10zM14 " +
            "5h-3l-1-1H6L5 5H2v2h12z",
        )
    }

    val Download: ImageVector by lazy {
        icon(
            name = "Download",
            pathData =
            "M19 9h-4V3H9v6H5l7 7 7-7zM5 18v2h14v-2H5z",
        )
    }

    val Error: ImageVector by lazy {
        icon(
            name = "Error",
            pathData =
            "M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm1 " +
            "15h-2v-2h2v2zm0-4h-2V7h2v6z",
        )
    }

    val History: ImageVector by lazy {
        icon(
            name = "History",
            pathData =
            "M13 3c-4.97 0-9 4.03-9 9H1l3.89 3.89.07.14L9 12H6c0-3.87 3.13-7 7-7s7 3.13 7 7-3.13 7-7 " +
            "7c-1.93 0-3.68-.79-4.94-2.06l-1.42 1.42C8.27 19.99 10.51 21 13 21c4.97 0 9-4.03 " +
            "9-9s-4.03-9-9-9zm-1 5v5l4.28 2.54.72-1.21-3.5-2.08V8H12z",
        )
    }

    val MoreVert: ImageVector by lazy {
        icon(
            name = "MoreVert",
            pathData =
            "M12 8c1.1 0 2-.9 2-2s-.9-2-2-2-2 .9-2 2 .9 2 2 2zm0 2c-1.1 0-2 .9-2 2s.9 2 2 2 2-.9 " +
            "2-2-.9-2-2-2zm0 6c-1.1 0-2 .9-2 2s.9 2 2 2 2-.9 2-2-.9-2-2-2z",
        )
    }

    val Movie: ImageVector by lazy {
        icon(
            name = "Movie",
            pathData =
            "M18 4l2 4h-3l-2-4h-2l2 4h-3l-2-4H8l2 4H7L5 4H4c-1.1 0-1.99.9-1.99 2L2 18c0 1.1.9 2 2 " +
            "2h16c1.1 0 2-.9 2-2V4h-4z",
        )
    }

    val MusicNote: ImageVector by lazy {
        icon(
            name = "MusicNote",
            pathData =
            "M12 3v10.55c-.59-.34-1.27-.55-2-.55-2.21 0-4 1.79-4 4s1.79 4 4 4 4-1.79 4-4V7h4V3h-6z",
        )
    }

    val PlayArrow: ImageVector by lazy {
        icon(
            name = "PlayArrow",
            pathData =
            "M8 5v14l11-7z",
        )
    }

    val Refresh: ImageVector by lazy {
        icon(
            name = "Refresh",
            pathData =
            "M17.65 6.35C16.2 4.9 14.21 4 12 4c-4.42 0-7.99 3.58-7.99 8s3.57 8 7.99 8c3.73 0 " +
            "6.84-2.55 7.73-6h-2.08c-.82 2.33-3.04 4-5.65 4-3.31 0-6-2.69-6-6s2.69-6 6-6c1.66 0 " +
            "3.14.69 4.22 1.78L13 11h7V4l-2.35 2.35z",
        )
    }

    val Settings: ImageVector by lazy {
        icon(
            name = "Settings",
            pathData =
            "M19.14 12.94c.04-.3.06-.61.06-.94 " +
            "0-.32-.02-.64-.07-.94l2.03-1.58c.18-.14.23-.41.12-.61l-1.92-3.32c-.12-.22-.37-.29-.59-.22l-2.39.96c-.5-.38-1.03-.7-1.62-.94l-.36-2.54c-.04-.24-.24-.41-.48-.41h-3.84c-.24 " +
            "0-.43.17-.47.41l-.36 2.54c-.59.24-1.13.57-1.62.94l-2.39-.96c-.22-.08-.47 0-.59.22L2.74 " +
            "8.87c-.12.21-.08.47.12.61l2.03 1.58c-.05.3-.09.63-.09.94s.02.64.07.94l-2.03 " +
            "1.58c-.18.14-.23.41-.12.61l1.92 3.32c.12.22.37.29.59.22l2.39-.96c.5.38 1.03.7 " +
            "1.62.94l.36 2.54c.05.24.24.41.48.41h3.84c.24 0 .44-.17.47-.41l.36-2.54c.59-.24 1.13-.56 " +
            "1.62-.94l2.39.96c.22.08.47 0 .59-.22l1.92-3.32c.12-.22.07-.47-.12-.61l-2.01-1.58zM12 " +
            "15.6c-1.98 0-3.6-1.62-3.6-3.6s1.62-3.6 3.6-3.6 3.6 1.62 3.6 3.6-1.62 3.6-3.6 3.6z",
        )
    }

    val Share: ImageVector by lazy {
        icon(
            name = "Share",
            pathData =
            "M18 16.08c-.76 0-1.44.3-1.96.77L8.91 " +
            "12.7c.05-.23.09-.46.09-.7s-.04-.47-.09-.7l7.05-4.11c.54.5 1.25.81 2.04.81 1.66 0 3-1.34 " +
            "3-3s-1.34-3-3-3-3 1.34-3 3c0 .24.04.47.09.7L8.04 9.81C7.5 9.31 6.79 9 6 9c-1.66 0-3 " +
            "1.34-3 3s1.34 3 3 3c.79 0 1.5-.31 2.04-.81l7.12 4.16c-.05.21-.08.43-.08.65 0 1.61 1.31 " +
            "2.92 2.92 2.92s2.92-1.31 2.92-2.92-1.31-2.92-2.92-2.92z",
        )
    }

    val GridView: ImageVector by lazy {
        icon(
            name = "GridView",
            pathData =
            "M20 2H4c-1.1 0-2 .9-2 2v16c0 1.1.9 2 2 2h16c1.1 0 2-.9 2-2V4c0-1.1-.9-2-2-2zM8 " +
            "20H4v-4h4v4zm0-6H4v-4h4v4zm0-6H4V4h4v4zm6 12h-4v-4h4v4zm0-6h-4v-4h4v4zm0-6h-4V4h4v4zm6 " +
            "12h-4v-4h4v4zm0-6h-4v-4h4v4zm0-6h-4V4h4v4z",
        )
    }

    val ViewList: ImageVector by lazy {
        icon(
            name = "ViewList",
            pathData =
            "M3 14h4v-4H3v4zm0 5h4v-4H3v4zM3 9h4V5H3v4zm5 5h13v-4H8v4zm0 5h13v-4H8v4zM8 5v4h13V5H8z",
        )
    }

    val Close: ImageVector by lazy {
        icon(
            name = "Close",
            pathData =
            "M19 6.41L17.59 5 12 10.59 6.41 5 5 6.41 10.59 12 5 17.59 6.41 19 12 13.41 17.59 19 19 " +
            "17.59 13.41 12z",
        )
    }

    val SelectAll: ImageVector by lazy {
        icon(
            name = "SelectAll",
            pathData =
            "M3 5h2V3c-1.1 0-2 .9-2 2zm0 8h2v-2H3v2zm4 8h2v-2H7v2zM3 9h2V7H3v2zm10-6h-2v2h2V3zm6 " +
            "0v2h2c0-1.1-.9-2-2-2zM5 21v-2H3c0 1.1.9 2 2 2zm-2-4h2v-2H3v2zM9 3H7v2h2V3zm2 " +
            "18h2v-2h-2v2zm8-8h2v-2h-2v2zm0 8c1.1 0 2-.9 2-2h-2v2zm0-12h2V7h-2v2zm0 8h2v-2h-2v2zm-4 " +
            "4h2v-2h-2v2zm0-16h2V3h-2v2zM7 17h10V7H7v10zm2-8h6v6H9V9z",
        )
    }

    val Check: ImageVector by lazy {
        icon(
            name = "Check",
            pathData =
            "M9 16.2L4.8 12l-1.4 1.4L9 19 21 7l-1.4-1.4L9 16.2z",
        )
    }

    val CheckCircleOutline: ImageVector by lazy {
        icon(
            name = "CheckCircleOutline",
            pathData =
            "M12 2C6.48 2 2 6.48 2 12s4.48 10 10 10 10-4.48 10-10S17.52 2 12 2zm0 18c-4.41 " +
            "0-8-3.59-8-8s3.59-8 8-8 8 3.59 8 8-3.59 8-8 8zm4.59-12.42L10 14.17l-2.59-2.58L6 13l4 4 " +
            "8-8z",
        )
    }

    /** Bangun [ImageVector] 24dp dari data path SVG. */
    private fun icon(name: String, pathData: String): ImageVector = ImageVector.Builder(
        name = name,
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        addPath(
            pathData = PathParser().parsePathString(pathData).toNodes(),
            fill = SolidColor(Color.Black),
        )
    }.build()
}
