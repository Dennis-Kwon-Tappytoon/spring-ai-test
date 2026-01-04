package me.kkywalk2.springaitest.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class TranslationDataLoader implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(TranslationDataLoader.class);

    private final VectorStore vectorStore;

    public TranslationDataLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @Override
    public void run(String... args) {
        log.info("Loading initial translation examples into VectorStore...");

        List<Document> translationExamples = createSampleTranslations();
        vectorStore.add(translationExamples);

        log.info("Loaded {} translation examples", translationExamples.size());
    }

    private List<Document> createSampleTranslations() {
        return List.of(
            // Exclamations - surprise
            new Document(
                "English: 'What the heck?!' | French: 'C'est quoi ce délire?!' | German: 'Was zum Teufel?!'",
                Map.of("type", "exclamation", "tone", "casual", "context", "surprise")
            ),
            new Document(
                "English: 'No way!' | French: 'Pas possible!' | German: 'Auf keinen Fall!'",
                Map.of("type", "exclamation", "tone", "informal", "context", "disbelief")
            ),
            new Document(
                "English: 'Are you kidding me?!' | French: 'Tu te moques de moi?!' | German: 'Willst du mich verarschen?!'",
                Map.of("type", "exclamation", "tone", "frustrated", "context", "disbelief")
            ),

            // Emotional expressions
            new Document(
                "English: 'I'm so done with this...' | French: 'J'en ai marre...' | German: 'Ich hab die Nase voll...'",
                Map.of("type", "expression", "tone", "frustrated", "context", "exhaustion")
            ),
            new Document(
                "English: 'This is awesome!' | French: 'C'est trop génial!' | German: 'Das ist der Hammer!'",
                Map.of("type", "expression", "tone", "excited", "context", "positive")
            ),
            new Document(
                "English: 'I can't believe it!' | French: 'J'y crois pas!' | German: 'Das glaub ich nicht!'",
                Map.of("type", "expression", "tone", "shocked", "context", "surprise")
            ),

            // Casual greetings and responses
            new Document(
                "English: 'Hey, what's up?' | French: 'Salut, ça va?' | German: 'Hey, was geht?'",
                Map.of("type", "greeting", "tone", "casual", "context", "friendly")
            ),
            new Document(
                "English: 'Later!' | French: 'À plus!' | German: 'Bis dann!'",
                Map.of("type", "farewell", "tone", "casual", "context", "friendly")
            ),

            // Sound effects / Onomatopoeia
            new Document(
                "English: 'BOOM!' | French: 'BOUM!' | German: 'BUMM!'",
                Map.of("type", "sfx", "tone", "neutral", "context", "explosion")
            ),
            new Document(
                "English: 'Whoosh!' | French: 'Fwoush!' | German: 'Wusch!'",
                Map.of("type", "sfx", "tone", "neutral", "context", "movement")
            ),
            new Document(
                "English: '*sigh*' | French: '*soupir*' | German: '*seufz*'",
                Map.of("type", "sfx", "tone", "neutral", "context", "emotion")
            ),

            // Youth slang
            new Document(
                "English: 'Dude, that was totally awesome!' | French: 'Mec, c'était trop génial!' | German: 'Alter, das war echt der Hammer!'",
                Map.of("type", "slang", "tone", "casual", "context", "excitement")
            ),
            new Document(
                "English: 'That's so lame...' | French: 'C'est trop nul...' | German: 'Das ist so lahm...'",
                Map.of("type", "slang", "tone", "dismissive", "context", "negative")
            ),

            // Action dialogue
            new Document(
                "English: 'Watch out!' | French: 'Attention!' | German: 'Pass auf!'",
                Map.of("type", "action", "tone", "urgent", "context", "warning")
            ),
            new Document(
                "English: 'Let's go!' | French: 'Allons-y!' | German: 'Los geht's!'",
                Map.of("type", "action", "tone", "energetic", "context", "movement")
            ),

            // Romantic/emotional
            new Document(
                "English: 'My heart is racing...' | French: 'Mon cœur bat la chamade...' | German: 'Mein Herz rast...'",
                Map.of("type", "romantic", "tone", "emotional", "context", "love")
            ),
            new Document(
                "English: 'I... I like you.' | French: 'Je... Tu me plais.' | German: 'Ich... Ich mag dich.'",
                Map.of("type", "romantic", "tone", "shy", "context", "confession")
            )
        );
    }
}
