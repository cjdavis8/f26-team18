<#import "../layout.ftlh" as l>

<@l.layout title="PetPal - Edit Pet">

<section class="section" style="background: #4c824c; padding:1rem; margin:2rem;">
      <div class="container">
        <h1 style="font-size: 2rem; font-weight: 700;">Edit Pet Information</h1>
        <p class="text-muted">Update your pet's details below</p>
      </div>
    </section>

    <section class="section" style="padding: 1rem;">
        <div class="container" style="max-width: 800px; max-height:fit-content;">
        <div class="card" style="padding:1rem">

            <form action="/customer/pets/${pet.id()?c}/edit" method="post">

                <div class="mb-3">
                    <label for="name">Pet's Name</label><input id="name" name="name" value="${pet.name()}" required
                    maxlength="100">
                </div>
                <div class="mb-3">
                    <label for="breed">Pet's Breed</label><input id="breed" name="breed" value="${pet.breed()}" required
                    maxlength="100">
                </div>
                <div class="mb-3">
                    <label for="age">Age</label><input id="age" name="age" type="number" value="${pet.age()?c}" required
                    min="0" max="100">
                </div>
                <div class="mb-3">
                    <label for="weight">Weight (lbs)</label><input id="weight" name="weight" type="number" value="${pet.weight()?c}" required
                    min="1" max="2000">
                </div>
                    <!-- Submit / cancel Buttons -->
                <div class="mb-3">
                    <button class="btn btn-primary" type="submit">Save Changes</button>
                    <a class="btn btn-outline" href="/customer/pets/${pet.id()?c}/profile">Cancel</a>
                </div>

            </form>
            </div>
        </div>
    </section>

</@l.layout>
