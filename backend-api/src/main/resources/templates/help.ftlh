<#import "layout.ftlh" as l>

<@l.layout title="PetPal - Help & FAQ">
<div class="container my-5">

  <!-- PAGE HEADER -->
  <div class="mb-4 pb-3 border-bottom">
    <h1 class="mb-1">Help &amp; Frequently Asked Questions</h1>
    <p class="text-muted mb-0">
      Quick answers for pet owners and grooming providers using PetPal.
    </p>
  </div>

  <!-- COMMON QUESTIONS -->
  <div class="row g-4 mb-5">
    <div class="col-md-6">
      <div class="card h-100 p-4 shadow-sm">
        <h2 class="h5">For Pet Owners</h2>
        <div class="mb-3">
          <strong class="d-block">How do I book a grooming session?</strong>
          <span class="text-muted small">
            Go to <a href="/services">Services &amp; Providers</a>, pick a groomer, and check their listed services and availability.
          </span>
        </div>
        <div class="mb-3">
          <strong class="d-block">How can I prepare my pet for grooming?</strong>
          <span class="text-muted small">
            Take your pet for a short walk beforehand, share any anxiety or health notes, and bring vaccination or comfort details if requested.
          </span>
        </div>
        <div>
          <strong class="d-block">Can I leave a review after a visit?</strong>
          <span class="text-muted small">
            Yes—once an appointment is completed, you can leave a rating and comment on the provider's profile.
          </span>
        </div>
      </div>
    </div>

    <div class="col-md-6">
      <div class="card h-100 p-4 shadow-sm">
        <h2 class="h5">For Grooming Providers</h2>
        <div class="mb-3">
          <strong class="d-block">How do I reply to a client review?</strong>
          <span class="text-muted small">
            Log into your provider account, open your profile page, and click <strong>Reply to Review</strong> on the review you want to answer.
          </span>
        </div>
        <div class="mb-3">
          <strong class="d-block">Where do I manage upcoming appointments?</strong>
          <span class="text-muted small">
            Log in and visit <a href="/provider/appointments">Appointments</a> to view bookings or mark completed visits.
          </span>
        </div>
        <div>
          <strong class="d-block">Why don't I see the reply button on a review?</strong>
          <span class="text-muted small">
            Replies are only available when you are logged in as the provider who owns that profile page.
          </span>
        </div>
      </div>
    </div>
  </div>

  <!-- CONTACT / NEXT STEP BOX -->
  <div class="d-flex flex-wrap align-items-center justify-content-between gap-3 p-3 bg-light rounded border">
    <div>
      <strong class="d-block">Still need help?</strong>
      <span class="text-muted small">Reach out to our support team at support@petpal.example.</span>
    </div>
    <a href="/about" class="btn btn-outline-success btn-sm">About Our Grooming Care</a>
  </div>

</div>
</@l.layout>