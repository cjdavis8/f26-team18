<#import "../layout.ftlh" as l>

<@l.layout title="PetPal - Pet Profile">

  <div class="container">

    <!-- Header -->
    <section class="section" style="background: var(--light-gray);">
      <div class="container">
        <h1 style="font-size: 2rem; font-weight: 700;">${pet.name()}'s Profile</h1>
        <p class="text-muted">View and update your pet's information.</p>
      </div>
    </section>

    <!-- Pet Profile Content -->
    <section class="section">
      <div class="container" style="max-width: 800px;">

        <!-- Pet Info Card -->
        <div class="pet-card" style="margin-bottom: 2rem;">
          <div class="card-header">
            <h2 style="margin: 1; font-size: 2.3rem; font-weight: 700; text-align:center;">${pet.name()}</h2>
          </div>

          <div class="card-content" style="margin:2rem">
            <div class="row">
              <div class="col-sm">
                <div class="pet-portrait">
                  <img src="/tachanka.jpg" alt="${pet.name()}" style="width: 300px; height:fit-content; align-self: center;">
                </div>
              </div>
              <div class="col-sm">
                <div>
                  <p class="text-muted" style="margin-bottom: 0.25rem;">Breed</p>
                  <p style="font-weight: 600;">${pet.breed()}</p>
                </div>
                <div>
                  <p class="text-muted" style="margin-bottom: 0.25rem;">Weight</p>
                  <p style="font-weight: 600;">${pet.weight()?c} lbs</p>
                </div>
                <div>
                  <p class="text-muted" style="margin-bottom: 0.25rem;">Age</p>
                  <p style="font-weight: 600;">${pet.age()?c}</p>
                </div>
              </div>
            </div>
            <button class="btn btn-success" style="width: 100%; margin-top: 1rem; text-align: center; padding: 0.75rem 1rem;" onclick="window.location.href='/customer/pets/${pet.id()?c}/edit'">Edit Pet Info</button>
            <a class="btn btn-outline" href="/customer/profile" style="width: 100%; margin-top: 1rem; text-align: center; padding: 0.75rem 1rem;">Back to Profile</a>
          </div>
        </div>

        <!-- Delete Pet Card -->
        <div class="card" style="margin-bottom: 2rem;">
          <div class="card-header">
            <h2 style="margin: 0; font-size: 1.3rem; font-weight: 700;">Pet Settings</h2>
          </div>
          <div class="card-content">
            <form action="/customer/pets/${pet.id()?c}/delete" method="post" onsubmit="return confirm('Delete ${pet.name()?js_string}? This cannot be undone.');">
              <button type="submit" class="btn btn-danger" style="width: 100%; text-align: left; padding: 0.75rem 1rem; color: white; border-color: var(--danger-color);">Delete Pet</button>
            </form>
          </div>
        </div>

      </div>
    </section>

  </div>
</@l.layout>
