package dev.mrksvt.reelsdownloader.ui.screen

import dev.mrksvt.reelsdownloader.data.db.DownloadJobEntity
import dev.mrksvt.reelsdownloader.domain.JobStatus
import org.junit.Assert.assertEquals
import org.junit.Test

class HistoryCopyLinkTest {
    @Test
    fun successfulEntryUsesOriginalSourceUrl() {
        val job = historyJob(JobStatus.DONE, "https://www.instagram.com/reel/success/")

        assertEquals(job.url, sourceLinkForCopy(job))
    }

    @Test
    fun failedEntryUsesOriginalSourceUrl() {
        val job = historyJob(JobStatus.FAILED, "https://youtu.be/failure")

        assertEquals(job.url, sourceLinkForCopy(job))
    }

    private fun historyJob(status: JobStatus, sourceUrl: String) = DownloadJobEntity(
        id = status.name,
        url = sourceUrl,
        platform = "youtube",
        type = "VIDEO",
        requestedQuality = "BEST",
        requestedBitrate = "BEST",
        status = status.name,
        uri = if (status == JobStatus.DONE) "content://media/video/1" else null,
    )
}
