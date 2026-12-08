<#import "layout.ftlh" as l>

<@l.layout title="PetPal - About Our Grooming Care">
<div class="container my-5">

  <!-- PAGE HEADER -->
  <div class="mb-4 pb-3 border-bottom">
    <h1 class="mb-1">About Our Pet Grooming Service</h1>
    <p class="text-muted mb-0">
      Calm, one-on-one grooming focused on coat health, skin comfort, and low-stress handling.
    </p>
  </div>

  <!-- CORE DETAILS -->
  <div class="row g-4 mb-5">
    <div class="col-md-6">
      <div class="card h-100 p-4 shadow-sm">
        <h2 class="h5">How We Groom</h2>
        <p class="text-muted mb-3">
          Every appointment starts with a quick coat and skin check so we can pick gentle,
          soap-free shampoos and avoid rushing anxious or senior pets.
        </p>
        <ul class="list-unstyled mb-0">
          <li class="mb-2">• Low-stress, cage-free drying whenever possible</li>
          <li class="mb-2">• Breed-appropriate trims, de-shedding, and nail care</li>
          <li class="mb-0">• Sanitized tools and fresh towels between every pet</li>
        </ul>
      </div>
    </div>

    <div class="col-md-6">
      <div class="card h-100 p-4 shadow-sm">
        <h2 class="h5">What to Expect at Your Visit</h2>
        <p class="text-muted mb-3">
          We keep sessions predictable and transparent so owners know what happens from drop-off
          to pickup.
        </p>
        <ul class="list-unstyled mb-0">
          <li class="mb-2">• Clear notes on matting, skin dryness, or ear care</li>
          <li class="mb-2">• Paced sessions tailored to shy puppies and older dogs</li>
          <li class="mb-0">• Easy booking and direct feedback from your groomer</li>
        </ul>
      </div>
    </div>
  </div>

  <!-- QUICK STANDARDS TABLE -->
  <div class="card p-4 shadow-sm mb-5">
    <h2 class="h5 mb-3">Care Standards at a Glance</h2>
    <div class="table-responsive">
      <table class="table table-borderless align-middle mb-0">
        <tbody>
          <tr class="border-bottom">
            <th scope="row" class="text-nowrap" style="width: 220px;">Handling Approach</th>
            <td class="text-muted">Calm, patient pacing with rest breaks for nervous pets</td>
          </tr>
          <tr class="border-bottom">
            <th scope="row" class="text-nowrap">Products Used</th>
            <td class="text-muted">pH-balanced shampoos, conditioners, and ear cleaners suited for sensitive skin</td>
          </tr>
          <tr>
            <th scope="row" class="text-nowrap">Cleanliness</th>
            <td class="text-muted">Disinfected clippers, shears, tables, and bathing stations after each client</td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>

  <!-- SIMPLE LINK TO BROWSE PROVIDERS -->
  <div class="d-flex flex-wrap align-items-center justify-content-between gap-3 p-3 bg-light rounded border">
    <span class="text-muted">Ready to check availability or read client reviews?</span>
    <a href="/services" class="btn btn-success btn-sm">Browse Groomers &amp; Services</a>
  </div>

</div>
</@l.layout>