# Fix Room Database Implementation

The current Room implementation is incomplete and contains several errors, including unresolved symbols in `TrackDao`, missing entity annotations in `AudioFile`, and incorrect repository/database instantiation in ViewModels.

## Proposed Changes

### [Component Name] Room Database Setup

#### [MODIFY] [AudioFile.kt](file:///C:/Users/howar/Desktop/Kotlin/Nimbus/app/src/main/java/com/roxok/nimbus/data/AudioFile.kt)
- Add `@Entity(tableName = "songs")` annotation.
- Add `@PrimaryKey` to the `id` field.

#### [NEW] [Converters.kt](file:///C:/Users/howar/Desktop/Kotlin/Nimbus/app/src/main/java/com/roxok/nimbus/data/Converters.kt)
- Implement `TypeConverter` for `Uri` (converting to/from String).

#### [MODIFY] [TrackDao.kt](file:///C:/Users/howar/Desktop/Kotlin/Nimbus/app/src/main/java/com/roxok/nimbus/data/TrackDao.kt)
- Add `@Query("DELETE FROM songs") suspend fun clearAllSongs()` to match its usage in `AudioFileRepository`.

#### [NEW] [MusicDatabase.kt](file:///C:/Users/howar/Desktop/Kotlin/Nimbus/app/src/main/java/com/roxok/nimbus/data/MusicDatabase.kt)
- Create the `RoomDatabase` abstract class, including the `TrackDao` and a singleton instance provider.

### [Component Name] Repository and ViewModels

#### [MODIFY] [AudioFileRepository.kt](file:///C:/Users/howar/Desktop/Kotlin/Nimbus/app/src/main/java/com/roxok/nimbus/data/AudioFileRepository.kt)
- (Optional) Clean up unused parameters or warnings if they interfere with compilation.

#### [MODIFY] [LibraryViewModel.kt](file:///C:/Users/howar/Desktop/Kotlin/Nimbus/app/src/main/java/com/roxok/nimbus/ui/screen/libraryScreen/LibraryViewModel.kt)
- Correctly instantiate `AudioFileRepository` by providing `MediaReader` and `TrackDao`.

#### [MODIFY] [MainTrackViewModel.kt](file:///C:/Users/howar/Desktop/Kotlin/Nimbus/app/src/main/java/com/roxok/nimbus/ui/screen/trackScreen/data/MainTrackViewModel.kt)
- Correctly instantiate `AudioFileRepository` (fix `datab` typo and provide missing arguments).

### [Component Name] Dependencies

#### [MODIFY] [libs.versions.toml](file:///C:/Users/howar/Desktop/Kotlin/Nimbus/gradle/libs.versions.toml)
- Add versions and library definitions for `room-runtime`, `room-ktx`, and `room-compiler`.

#### [MODIFY] [app/build.gradle.kts](file:///C:/Users/howar/Desktop/Kotlin/Nimbus/app/build.gradle.kts)
- Add necessary Room dependencies using the new definitions.

## Verification Plan

### Automated Tests
- Run `gradle build` to ensure all unresolved symbol errors are fixed.
- (If time permits) Add a simple unit test for `TrackDao`.

### Manual Verification
- Deploy the app to a device/emulator and verify that audio files are correctly cached and displayed from the database.
