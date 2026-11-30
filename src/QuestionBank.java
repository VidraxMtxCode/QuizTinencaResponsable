import java.util.ArrayList;
import java.util.Random;

public class QuestionBank {

    // Colección de todas las preguntas (array estático: tamaño fijo)
    private Question[] questions;

    // Constructor: carga las 40 preguntas al crear el QuestionBank
    public QuestionBank() {
        questions = new Question[] {

                // ===================== CATS (20) =====================
                new Question("What should a cat always have available?", "Cats",
                        new Answer[] {
                                new Answer('A', "Milk", false),
                                new Answer('B', "Fresh water", true),
                                new Answer('C', "Juice", false)
                        }),
                new Question("Which of these foods is toxic for cats?", "Cats",
                        new Answer[] {
                                new Answer('A', "Chocolate", true),
                                new Answer('B', "Cooked chicken", false),
                                new Answer('C', "Cat food", false)
                        }),
                new Question("Why do cats need a scratching post?", "Cats",
                        new Answer[] {
                                new Answer('A', "To sleep on it", false),
                                new Answer('B', "To eat from it", false),
                                new Answer('C', "To keep their claws healthy", true)
                        }),
                new Question("Where should you put a cat's litter box?", "Cats",
                        new Answer[] {
                                new Answer('A', "Right next to its food", false),
                                new Answer('B', "In a quiet and clean place", true),
                                new Answer('C', "Outside the house", false)
                        }),
                new Question("How often should you clean the litter box?", "Cats",
                        new Answer[] {
                                new Answer('A', "Every day", true),
                                new Answer('B', "Once a month", false),
                                new Answer('C', "Never", false)
                        }),
                new Question("What is the best way to get a new cat?", "Cats",
                        new Answer[] {
                                new Answer('A', "Buy one from an internet ad", false),
                                new Answer('B', "Win one as a prize", false),
                                new Answer('C', "Adopt one from an animal shelter", true)
                        }),
                new Question("What does it usually mean when a cat purrs?", "Cats",
                        new Answer[] {
                                new Answer('A', "It is angry", false),
                                new Answer('B', "It is relaxed and happy", true),
                                new Answer('C', "It wants to go outside", false)
                        }),
                new Question("Why is it a good idea to sterilize a cat?", "Cats",
                        new Answer[] {
                                new Answer('A', "To avoid unwanted kittens", true),
                                new Answer('B', "To make it grow bigger", false),
                                new Answer('C', "To change its colour", false)
                        }),
                new Question("What is a microchip for?", "Cats",
                        new Answer[] {
                                new Answer('A', "To play music", false),
                                new Answer('B', "To make the cat faster", false),
                                new Answer('C', "To identify the cat if it gets lost", true)
                        }),
                new Question("Is cow's milk good for adult cats?", "Cats",
                        new Answer[] {
                                new Answer('A', "Yes, every day", false),
                                new Answer('B', "No, many cats can't digest it well", true),
                                new Answer('C', "Only at night", false)
                        }),
                new Question("How many hours a day does a cat usually sleep?", "Cats",
                        new Answer[] {
                                new Answer('A', "Between 12 and 16 hours", true),
                                new Answer('B', "Only 2 hours", false),
                                new Answer('C', "24 hours", false)
                        }),
                new Question("Do indoor cats need to play?", "Cats",
                        new Answer[] {
                                new Answer('A', "No, they only need food", false),
                                new Answer('B', "Only on their birthday", false),
                                new Answer('C', "Yes, every day, to stay active", true)
                        }),
                new Question("Which plant is dangerous for cats?", "Cats",
                        new Answer[] {
                                new Answer('A', "Cat grass", false),
                                new Answer('B', "Lilies", true),
                                new Answer('C', "Catnip", false)
                        }),
                new Question("What do vaccines do for your cat?", "Cats",
                        new Answer[] {
                                new Answer('A', "Protect it from diseases", true),
                                new Answer('B', "Make its fur shiny", false),
                                new Answer('C', "Help it see in the dark", false)
                        }),
                new Question("What is the right way to pick up a cat?", "Cats",
                        new Answer[] {
                                new Answer('A', "By its tail", false),
                                new Answer('B', "By its ears", false),
                                new Answer('C', "Supporting its chest and back legs", true)
                        }),
                new Question("What should you do if a cat hisses at you?", "Cats",
                        new Answer[] {
                                new Answer('A', "Hug it", false),
                                new Answer('B', "Give it space", true),
                                new Answer('C', "Shout at it", false)
                        }),
                new Question("Why should you brush your cat?", "Cats",
                        new Answer[] {
                                new Answer('A', "To reduce hairballs", true),
                                new Answer('B', "To change its colour", false),
                                new Answer('C', "It is never necessary", false)
                        }),
                new Question("You are going on holiday. What do you do with your cat?", "Cats",
                        new Answer[] {
                                new Answer('A', "Leave it alone for a week", false),
                                new Answer('B', "Leave it in the street", false),
                                new Answer('C', "Ask someone you trust to take care of it", true)
                        }),
                new Question("How often should a healthy cat visit the vet for a check-up?", "Cats",
                        new Answer[] {
                                new Answer('A', "Never", false),
                                new Answer('B', "At least once a year", true),
                                new Answer('C', "Only when it is very old", false)
                        }),
                new Question("Is a cat a good surprise present?", "Cats",
                        new Answer[] {
                                new Answer('A', "No, the whole family must agree because it is a long commitment", true),
                                new Answer('B', "Yes, always", false),
                                new Answer('C', "Yes, if it is wrapped in paper", false)
                        }),

                // ===================== DOGS (20) =====================
                new Question("How often should you walk your dog?", "Dogs",
                        new Answer[] {
                                new Answer('A', "Once a week", false),
                                new Answer('B', "At least twice a day", true),
                                new Answer('C', "Never, if you have a garden", false)
                        }),
                new Question("Which of these foods is toxic for dogs?", "Dogs",
                        new Answer[] {
                                new Answer('A', "Carrots", false),
                                new Answer('B', "Plain rice", false),
                                new Answer('C', "Grapes", true)
                        }),
                new Question("What should you think about before adopting a dog?", "Dogs",
                        new Answer[] {
                                new Answer('A', "If you will have time and money to care for it for many years", true),
                                new Answer('B', "Only if it matches your clothes", false),
                                new Answer('C', "Nothing, just take it home", false)
                        }),
                new Question("What does it usually mean when a dog wags its tail?", "Dogs",
                        new Answer[] {
                                new Answer('A', "It is tired", false),
                                new Answer('B', "It is excited or happy", true),
                                new Answer('C', "It is cold", false)
                        }),
                new Question("What is the best way to train a dog?", "Dogs",
                        new Answer[] {
                                new Answer('A', "Shouting at it", false),
                                new Answer('B', "Ignoring it all day", false),
                                new Answer('C', "Using rewards when it behaves well", true)
                        }),
                new Question("Can you leave a dog inside a hot car?", "Dogs",
                        new Answer[] {
                                new Answer('A', "Never, it can be deadly", true),
                                new Answer('B', "Yes, for one hour", false),
                                new Answer('C', "Yes, if the radio is on", false)
                        }),
                new Question("What should a dog always have available?", "Dogs",
                        new Answer[] {
                                new Answer('A', "Fresh water", true),
                                new Answer('B', "Soda", false),
                                new Answer('C', "Sweets", false)
                        }),
                new Question("Why is dental care important for dogs?", "Dogs",
                        new Answer[] {
                                new Answer('A', "It isn't important", false),
                                new Answer('B', "It prevents tooth and gum problems", true),
                                new Answer('C', "It makes them bark less", false)
                        }),
                new Question("What must you do when your dog poops in the street?", "Dogs",
                        new Answer[] {
                                new Answer('A', "Walk away quickly", false),
                                new Answer('B', "Cover it with leaves", false),
                                new Answer('C', "Pick it up with a bag", true)
                        }),
                new Question("Why should a dog have a microchip?", "Dogs",
                        new Answer[] {
                                new Answer('A', "So it can be identified if it gets lost", true),
                                new Answer('B', "So it can watch TV", false),
                                new Answer('C', "So it runs faster", false)
                        }),
                new Question("Why is it important to socialize a puppy?", "Dogs",
                        new Answer[] {
                                new Answer('A', "So it never leaves the house", false),
                                new Answer('B', "So it learns to feel calm with people and other dogs", true),
                                new Answer('C', "It is not important", false)
                        }),
                new Question("What should you do before touching a dog you don't know?", "Dogs",
                        new Answer[] {
                                new Answer('A', "Ask the owner first", true),
                                new Answer('B', "Run towards it", false),
                                new Answer('C', "Pull its tail", false)
                        }),
                new Question("Where is the best place to get a dog?", "Dogs",
                        new Answer[] {
                                new Answer('A', "A random internet ad", false),
                                new Answer('B', "A street market", false),
                                new Answer('C', "An animal shelter", true)
                        }),
                new Question("Why should you take your dog to the vet?", "Dogs",
                        new Answer[] {
                                new Answer('A', "Only to cut its hair", false),
                                new Answer('B', "For vaccines and regular check-ups", true),
                                new Answer('C', "It is never necessary", false)
                        }),
                new Question("A dog barks a lot when it is left alone. What could be happening?", "Dogs",
                        new Answer[] {
                                new Answer('A', "It may feel bored or lonely", true),
                                new Answer('B', "It is practising singing", false),
                                new Answer('C', "It wants to be alone more", false)
                        }),
                new Question("Why shouldn't you give cooked chicken bones to a dog?", "Dogs",
                        new Answer[] {
                                new Answer('A', "Dogs don't like chicken", false),
                                new Answer('B', "They are too expensive", false),
                                new Answer('C', "They can break into sharp pieces and hurt it", true)
                        }),
                new Question("What does daily exercise do for a dog?", "Dogs",
                        new Answer[] {
                                new Answer('A', "Keeps it healthy and calm", true),
                                new Answer('B', "Makes it sick", false),
                                new Answer('C', "Nothing at all", false)
                        }),
                new Question("When should a dog usually be on a leash?", "Dogs",
                        new Answer[] {
                                new Answer('A', "Only inside the house", false),
                                new Answer('B', "In the street and in busy places", true),
                                new Answer('C', "Never", false)
                        }),
                new Question("Can an older dog be a great pet to adopt?", "Dogs",
                        new Answer[] {
                                new Answer('A', "No, only puppies are good pets", false),
                                new Answer('B', "No, older dogs can't learn anything", false),
                                new Answer('C', "Yes, older dogs also need a home and give a lot of love", true)
                        }),
                new Question("A dog has its tail between its legs. How does it probably feel?", "Dogs",
                        new Answer[] {
                                new Answer('A', "Scared or nervous", true),
                                new Answer('B', "Very happy", false),
                                new Answer('C', "Hungry", false)
                        })
        };
    }

    // Devuelve 'amount' preguntas al azar de la categoría indicada
    public Question[] getRandomQuestions(String category, int amount) {

        // 1. Filtrar: guardar solo las preguntas de la categoría pedida
        ArrayList<Question> filtered = new ArrayList<>();
        for (Question q : questions) {
            if (q.getCategory().equals(category)) {
                filtered.add(q);
            }
        }

        // Si piden más preguntas de las que hay, se dan todas las que hay
        if (amount > filtered.size()) {
            amount = filtered.size();
        }

        // 2. Elegir al azar sin repetir
        Random random = new Random();
        Question[] selected = new Question[amount];
        for (int i = 0; i < amount; i++) {
            int index = random.nextInt(filtered.size()); // posición al azar
            selected[i] = filtered.remove(index);        // la coge y la quita de la lista
        }

        // 3. Devolver las preguntas elegidas
        return selected;
    }
}
