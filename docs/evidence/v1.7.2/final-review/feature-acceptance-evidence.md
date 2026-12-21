# Feature acceptance evidence

Baseline: archived v1.7.2 JUnit results.
Automated evidence does not constitute team approval.

## Issue #11

- Matching tests: 36
- Passed: 36
- Final acceptance: pending team review.

- uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEventTest.quietCornerRequiresTimeAndRestoresGradually(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEventTest.quietCornerCannotBeFarmed(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEventTest.supportsFiveDistinctTypes(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEventTest.duckDiscoveryIsRecorded(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEventTest.movingOrLeavingPreventsRecovery(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEventTest.ambushOnlyAcceleratesNearbyGeese(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEventTest.freshEventStartsUnactivated(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEventTest.pauseFreezesHazardsAndRecovery(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEventTest.rainOnlySlowsPlayersInsidePuddles(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEventTest.hiddenZonesHaveNoEffectsBeforeDiscovery(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEventTest.rediscoveryDoesNotRestartExpiredHazard(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEventTest.unusedRecoveryIsPreservedAtFullHealth(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.EventInventoryIntegrationTest.backpackCannotBeCollectedTwice(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.EventInventoryIntegrationTest.rainAndAmbushCanCoexistIndependently(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.EventInventoryIntegrationTest.backpackAddsTwoBread(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.EventInventoryIntegrationTest.eventPositionCannotBeModifiedExternally(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.EventInventoryIntegrationTest.backpackMergesExistingItemTypes(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.EventInventoryIntegrationTest.backpackAddsFiveOats(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.EventInventoryIntegrationTest.backpackPreservesSelectedSlot(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.EventInventoryIntegrationTest.ambushExpiresBeforeRain(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.EventInventoryIntegrationTest.backpackDoesNotCountAsItemUse(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.HiddenEventBoundaryTest.repeatedActivationPreservesState(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.HiddenEventBoundaryTest.activationRadiusIsConsistent(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.HiddenEventBoundaryTest.activationChangesState(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.HiddenEventBoundaryTest.storesEventCoordinates(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.HiddenEventBoundaryTest.startsInactive(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.HiddenEventBoundaryTest.returnedCoordinatesCannotModifyEvent(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.PersistentWeatherTest.cloudMovesDuringActiveTime(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.PersistentWeatherTest.firstThirtySecondsRemainClear(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.PersistentWeatherTest.cloudEventuallyDisappears(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.PersistentWeatherTest.repeatedWeatherStaysWithinMap(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.PersistentWeatherTest.zeroDeltaFreezesWeather(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.PersistentWeatherTest.noCloudAtRoundStart(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.PersistentWeatherTest.rejectsInvalidTime(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.PersistentWeatherTest.cloudAppearsWithinFirstMinute(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.PersistentWeatherTest.newRoundResetsWeather(): PASS

## Issue #12

- Matching tests: 42
- Passed: 42
- Final acceptance: pending team review.

- uk.ac.york.eng1.goosepatrol.audio.AudioLifecycleTest.pauseAndResumeControlMusic(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.pauseMenuCanChangeDifficulty(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.freshRoundStartsPaused(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.losingWindowFocusPausesRound(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.pausePreservesSupplyCooldown(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.supplyProgressCancelsWhenRoundPaused(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.pauseAndResumePreserveElapsedTime(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.screenLifecyclePreservesPausedRound(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.escapePausesRunningRound(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.pauseMenuResumeStartsRound(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.resumeAdvancesActiveTime(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.pausedFrameDoesNotConsumeTime(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.pauseMenuCanReturnToMainMenu(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.gardenPauseFreezesTimerAndMovement(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.pauseMenuQuitExitsApplication(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.campusGardenPausePreservesSharedCountdown(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameScreenIntegrationTest.pauseMenuCanRestartRound(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameTimerBoundaryTest.repeatedPauseAndResume(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameTimerTest.pausedTimerDoesNotAdvance(): PASS
- uk.ac.york.eng1.goosepatrol.core.GameTimerTest.startsPaused(): PASS
- uk.ac.york.eng1.goosepatrol.core.MenuInteractionTest.pauseAudioSelectionWrapsToBack(): PASS
- uk.ac.york.eng1.goosepatrol.core.MenuInteractionTest.pauseHelpAndAudioPages(): PASS
- uk.ac.york.eng1.goosepatrol.core.MenuInteractionTest.pauseConfirmationCanBeCancelledWithEscape(): PASS
- uk.ac.york.eng1.goosepatrol.core.MenuInteractionTest.pauseAudioKeyboardAdjustsSoundVolume(): PASS
- uk.ac.york.eng1.goosepatrol.core.MenuInteractionTest.pauseAudioCanPreviewAndReturn(): PASS
- uk.ac.york.eng1.goosepatrol.core.MenuInteractionTest.pauseAudioMouseAdjustsMusicAndSound(): PASS
- uk.ac.york.eng1.goosepatrol.core.MenuInteractionTest.pauseMenuResumesWithKeyboard(): PASS
- uk.ac.york.eng1.goosepatrol.core.MenuInteractionTest.pauseHelpEnterReturnsToMainPage(): PASS
- uk.ac.york.eng1.goosepatrol.core.RoundPlayTimeTest.excludesPausedTime(): PASS
- uk.ac.york.eng1.goosepatrol.core.ScreenLifecycleTest.applicationPauseAndResumeReachCurrentScreen(): PASS
- uk.ac.york.eng1.goosepatrol.core.SupplyStationTest.pauseCancelsPartialInteraction(): PASS
- uk.ac.york.eng1.goosepatrol.effects.EffectManagerTest.pausePreservesDuration(): PASS
- uk.ac.york.eng1.goosepatrol.effects.EffectManagerTest.resumeContinuesCountdown(): PASS
- uk.ac.york.eng1.goosepatrol.effects.FeedingZoneTest.pausePreservesProgress(): PASS
- uk.ac.york.eng1.goosepatrol.effects.GooseBoostTest.pausePreservesDuration(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.AdventureEventTest.pauseFreezesHazardsAndRecovery(): PASS
- uk.ac.york.eng1.goosepatrol.hidden_event.LegacyEventCoverageTest.pauseAndResumePreserveRemainingDuration(): PASS
- uk.ac.york.eng1.goosepatrol.item.AreaItemTest.pausedAreaDoesNotExpire(): PASS
- uk.ac.york.eng1.goosepatrol.item.QualityIntegrationTest.inventoryEffectAndTimerRespectPauseAndResume(): PASS
- uk.ac.york.eng1.goosepatrol.item.SpecialItemTest.pausePreservesItemDuration(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.InputCoverageTest.pauseDelegatesToScreen(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.PlayerVitalsTest.pauseFreezesVitals(): PASS

## Issue #15

- Matching tests: 26
- Passed: 26
- Final acceptance: pending team review.

- uk.ac.york.eng1.goosepatrol.core.MenuInteractionTest.leaderboardCyclesDifficulty(): PASS
- uk.ac.york.eng1.goosepatrol.core.ScreenLifecycleTest.difficultyLeaderboardsRemainSeparate(): PASS
- uk.ac.york.eng1.goosepatrol.core.ScreenLifecycleTest.nicknameSubmissionUpdatesSessionLeaderboard(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.DifficultyLeaderboardsTest.normalScoresDoNotAppearInHard(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.DifficultyLeaderboardsTest.eachDifficultyHasFivePlaces(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.DifficultyLeaderboardsTest.easyScoresDoNotAppearInNormal(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.DifficultyLeaderboardsTest.nullDifficultyRejected(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.DifficultyLeaderboardsTest.rankingsSurviveDifficultySwitching(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.DifficultyLeaderboardsTest.newSessionStartsEmpty(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardStorageTest.restoresScoreInNewInstance(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardStorageTest.preservesIndependentDifficultyRankings(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardStorageTest.rejectedScoreDoesNotRewriteStorage(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardStorageTest.acceptedScoreFlushesImmediately(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardStorageTest.malformedRecordsDoNotPreventValidRecordsLoading(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardStorageTest.emptyStorageStartsEmpty(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardStorageTest.persistsOnlyFiveHighestScores(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardStorageTest.preservesEqualScoreOrder(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardStorageTest.failedSaveRestoresPreviousRanking(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardTest.preservesOrderForEqualScores(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardTest.trimsDisplayName(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardTest.retainsOnlyFiveHighestScores(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardTest.startsEmpty(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardTest.rejectsInvalidEntries(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardTest.rejectsNonQualifyingScore(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardTest.protectsInternalEntries(): PASS
- uk.ac.york.eng1.goosepatrol.leaderboard.LeaderboardTest.sortsScoresDescending(): PASS

## Issue #19

- Matching tests: 57
- Passed: 57
- Final acceptance: pending team review.

- uk.ac.york.eng1.goosepatrol.core.DifficultyWaveTest.normalProgression(): PASS
- uk.ac.york.eng1.goosepatrol.core.DifficultyWaveTest.hardProgression(): PASS
- uk.ac.york.eng1.goosepatrol.core.DifficultyWaveTest.completeWaveSchedules(): PASS
- uk.ac.york.eng1.goosepatrol.core.DifficultyWaveTest.invalidWavesRejected(): PASS
- uk.ac.york.eng1.goosepatrol.core.DifficultyWaveTest.easyProgression(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.feedCountersReflectProgress(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.movementCannotCrossWorldBoundary(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.gooseCannotCrossSolidWall(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.invalidFeedRequirementRejected(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.zeroMultiplierPreventsMovement(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.dispersedGooseDoesNotBlockMovement(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.ordinaryDrawUsesActualBounds(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.dispersedGooseIsNotRendered(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.crowdAvoidancePreservesCollisionSafety(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.exactTargetDoesNotMoveGoose(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.dispersedGooseDoesNotPursue(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.directPursuitMovesTowardsTarget(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.movementCannotOverlapPlayer(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.movementCannotOvershootTarget(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.chargeDrawRestoresBatchColour(): PASS
- uk.ac.york.eng1.goosepatrol.geese.GooseNavigationRegressionTest.speedResetRestoresDefault(): PASS
- uk.ac.york.eng1.goosepatrol.geese.WaveGenerationTest.bossAppearsOnlyInConfiguredFinalWave(): PASS
- uk.ac.york.eng1.goosepatrol.geese.WaveGenerationTest.finalWaveBossDoesNotOverlapOtherGeese(): PASS
- uk.ac.york.eng1.goosepatrol.geese.WaveGenerationTest.generatedGeeseDoNotOverlap(): PASS
- uk.ac.york.eng1.goosepatrol.geese.WaveGenerationTest.failedSpawnDoesNotAdvanceWave(): PASS
- uk.ac.york.eng1.goosepatrol.geese.WaveGenerationTest.failedWavePreservesExistingGeese(): PASS
- uk.ac.york.eng1.goosepatrol.geese.WaveGenerationTest.invalidBossConfigurationIsRejected(): PASS
- uk.ac.york.eng1.goosepatrol.geese.WaveGenerationTest.secondWaveContainsThreeNewGeese(): PASS
- uk.ac.york.eng1.goosepatrol.geese.WaveGenerationTest.generatedGeeseDoNotOverlapPlayer(): PASS
- uk.ac.york.eng1.goosepatrol.geese.WaveGenerationTest.firstWaveContainsTwoGeese(): PASS
- uk.ac.york.eng1.goosepatrol.item.GameplayBalanceTest.castOutsideBoundaryIsRejected(): PASS
- uk.ac.york.eng1.goosepatrol.item.GameplayBalanceTest.diagonalDistanceUsesCircularBoundary(): PASS
- uk.ac.york.eng1.goosepatrol.item.GameplayBalanceTest.nonFiniteTargetIsRejected(): PASS
- uk.ac.york.eng1.goosepatrol.item.GameplayBalanceTest.castAtPlayerPositionIsAllowed(): PASS
- uk.ac.york.eng1.goosepatrol.item.GameplayBalanceTest.castAtExactBoundaryIsAllowed(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.distantPlayerDoesNotTriggerCharge(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.freezingCancelsCharge(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.warningCannotDamagePlayer(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.chargeDealsTwentyDamage(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.warnsBeforeCharging(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.independentChargesStack(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.normalAndChargePressureStack(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.missedChargeEntersRecovery(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.directionLocksDuringWarning(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.recoveryReturnsToChase(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.startsChasing(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.chargeCannotHitTwice(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.cooldownPreventsImmediateCharge(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.GooseChargeTest.bossChargeDealsFortyPressure(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.PressureBalanceTest.releasingSprintRestoresNormalSpeed(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.PressureBalanceTest.chargeRemainsActiveForExtendedDuration(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.PressureBalanceTest.chargeRejectsOutsideNewBoundary(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.PressureBalanceTest.chargeTriggersAtNewBoundary(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.PressureBalanceTest.sprintDoublesMovementSpeed(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.PressureBalanceTest.normalAttackRejectsBeyondNewBoundary(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.PressureBalanceTest.warningCannotEndPrematurely(): PASS
- uk.ac.york.eng1.goosepatrol.mechanics.PressureBalanceTest.normalAttackIncludesNewBoundary(): PASS

## Issue #20

- Matching tests: 732
- Passed: 732
- Final acceptance: pending team review.

