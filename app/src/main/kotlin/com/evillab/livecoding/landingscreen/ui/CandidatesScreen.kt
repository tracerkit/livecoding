package com.evillab.livecoding.landingscreen.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.evillab.livecoding.landingscreen.viewmodel.CandidateItem
import com.evillab.livecoding.landingscreen.viewmodel.CandidatesUiState
import com.evillab.livecodingapplication.R
import kotlin.collections.lastIndex


@Composable
fun CandidatesScreen(
    state: CandidatesUiState,
    onCandidateClick: (CandidateItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    when (state) {
        CandidatesUiState.Loading -> Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }

        CandidatesUiState.Empty -> Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                text = stringResource(R.string.candidates_empty),
                style = MaterialTheme.typography.bodyLarge,
            )
        }

        is CandidatesUiState.Content -> CandidatesList(
            candidates = state.candidates,
            onCandidateClick = onCandidateClick,
            modifier = modifier,
        )
    }
}

@Composable
private fun CandidatesList(
    candidates: List<CandidateItem>,
    onCandidateClick: (CandidateItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        itemsIndexed(
            items = candidates,
            key = { _, item -> item.id },
            contentType = { _, _ -> "candidate" },
        ) { index, item ->
            CandidateRow(item = item, onClick = onCandidateClick)
            if (index < candidates.lastIndex) {
                HorizontalDivider()
            }
        }
    }
}

@Composable
private fun CandidateRow(
    item: CandidateItem,
    onClick: (CandidateItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    ListItem(
        modifier = modifier.clickable { onClick(item) },
        headlineContent = { Text(item.name) },
        supportingContent = {
            Column {
                Text(
                    text = stringResource(
                        R.string.candidate_recruiter_request,
                        item.recruiterName,
                        item.requestName,
                    ),
                )
                item.description?.let { description ->
                    Text(
                        text = description,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        },
    )
}

/** Sample data for previews and the temporary MainActivity wiring. */
internal fun previewCandidates(count: Int = 20): List<CandidateItem> =
    List(count) { index ->
        CandidateItem(
            id = "candidate-$index",
            name = "Candidate $index",
            description = if (index % 3 == 0) "Senior Android developer, $index years of Kotlin" else null,
            recruiterName = "Recruiter ${index % 10}",
            requestName = "Request ${9 - index % 10}",
        )
    }

@Preview(showBackground = true)
@Composable
private fun CandidatesScreenContentPreview() {
    LiveCodingApplicationTheme {
        CandidatesScreen(
            state = CandidatesUiState.Content(previewCandidates()),
            onCandidateClick = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CandidatesScreenEmptyPreview() {
    LiveCodingApplicationTheme {
        CandidatesScreen(state = CandidatesUiState.Empty, onCandidateClick = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun CandidatesScreenLoadingPreview() {
    LiveCodingApplicationTheme {
        CandidatesScreen(state = CandidatesUiState.Loading, onCandidateClick = {})
    }
}
