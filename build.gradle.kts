// ...existing code...

plugins {
    // ...existing plugins...
    id("war") // Ensure the war plugin is applied
}

// ...existing code...

import org.gradle.api.tasks.bundling.War

// ...existing code...

tasks.named<War>("war") {
    // Configure the War task as needed
    // ...your configuration...
}

