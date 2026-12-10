<#import "../layout.ftlh" as l>

<@l.layout title="PetPal - Leave a Review">

<section class="section" style="background: #4c824c; padding:1rem; margin:2rem;">
      <div class="container">
        <h1 style="font-size: 2rem; font-weight: 700;">Leave a Review</h1>
        <p class="text-muted">${booking.serviceName()} with ${booking.providerName()} for ${booking.petName()}</p>
      </div>
    </section>

    <section class="section" style="padding: 1rem;">
        <div class="container" style="max-width: 800px; max-height:fit-content;">
        <div class="card" style="padding:1rem">

            <form action="/customer/bookings/${booking.id()?c}/review<#if editing>/edit</#if>" method="post">

                <div class="mb-3">
                    <label for="rating">Rating</label>
                    <select id="rating" name="rating" required>
                        <option value="">Select a rating...</option>
                        <option value="5">5 - Perfect</option>
                        <option value="4">4 - Good</option>
                        <option value="3">3 - Average</option>
                        <option value="2">2 - Bad</option>
                        <option value="1">1 - Awful</option>
                    </select>
                </div>
                <div class="mb-3">
                    <label for="comments">Comments (optional)</label>
                    <textarea id="comments" name="comments" rows="5" maxlength="2000" style="width: 100%;"><#if editing>${review.comment!""}</#if></textarea>
                </div>
                    <!-- Submit / cancel Buttons -->
                <div class="mb-3">
                    <button class="btn btn-primary" type="submit">${editing?then("Save Changes", "Submit Review")}</button>
                    <a class="btn btn-outline" href="/customer/dashboard">Cancel</a>
                </div>

            </form>

            <#if editing && review.replies?? && review.replies?has_content>
              <div class="mt-3 ps-3 border-start border-success bg-light p-2 rounded">
                <#list review.replies as reply>
                  <div class="small">
                    <strong class="text-success">Response from ${booking.providerName()}:</strong>
                    <p class="mb-0 text-muted">${reply.comment!""}</p>
                  </div>
                </#list>
              </div>
            </#if>
            </div>
        </div>
    </section>

</@l.layout>
