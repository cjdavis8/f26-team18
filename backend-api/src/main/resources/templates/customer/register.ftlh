<#import "../layout.ftlh" as l>

<@l.layout title="PetPal - Register as a Customer">
    <section class="section" style="padding: 2rem;">
        <div class="container" style="max-width: 800px; max-height: fit-content;">
            <div class="card">
                <div class="card-content">
                    <h2 class="text-center mb-4" style="font-weight: 700; font-size: 1.8rem; margin-top: 1rem">Join PetPal</h2>
                    <p class="text-center text-muted mb-4">Create your customer profile and find your petcare solution</p>

                    <form action="/customer/register" method="post" id="customerForm" style="margin-left: 5rem; margin-right: 5rem">
                        <!-- Personal Information -->
                        <h3>Personal Information</h3>

                        <div class="form-group">
                            <label for="name">Full Name</label><br>
                            <input type="text" id="name" name="name" placeholder="Corina" required>
                        </div>


                        <div class="form-group">
                            <label for="email">Email Address</label><br>
                            <input type="email" id="email" name="email" placeholder="corina@example.com" required>
                        </div>

                        <div class="form-group">
                            <label for="password">Password</label><br>
                            <input type="password" id="password" name="password" placeholder="••••••••" required>
                        </div>

                         <!-- Pet Information -->
                        <h3>Pet Information</h3>
                            <div id="petList">
                                <div class="pet-entry">
                                    <h4 class="pet-entry-title" style="font-size: 1.1rem;">Pet 1</h4>

                                    <div class="form-group">
                                        <label>Pet's Name</label><br>
                                        <input type="text" name="petName" placeholder="Tachanka" maxlength="100" required>
                                    </div>

                                    <div class="form-group">
                                        <label>Pet's Breed</label><br>
                                        <input type="text" name="breed" placeholder="Newfoundland" maxlength="100" required>
                                    </div>

                                    <div class="form-group">
                                        <label>Age</label><br>
                                        <input type="number" name="age" placeholder="7" min="0" max="100" required>
                                    </div>

                                    <div class="form-group">
                                        <label>Weight (lbs)</label><br>
                                        <input type="number" name="weight" placeholder="150" min="1" max="2000" required>
                                    </div>
                                </div>
                            </div>

                            <div class="form-group">
                                <button type="button" id="addPetBtn" class="btn btn-secondary btn-sm" style="margin-top: 1rem">Add Another Pet</button>
                            </div>

                        <!-- Terms -->
                        <div class="form-group" style="margin-top: 1.5rem;">
                            <label style="display: flex; align-items: flex-start; margin: 0;">
                                <input type="checkbox" id="terms" required style="width: auto; margin-right: 0.5rem; margin-top: 0.25rem;">
                                <span>I agree to the Terms of Service and Privacy Policy</span>
                            </label>
                        </div>

                        <!-- Submit Button -->
                        <button type="submit" class="btn btn-primary btn-large" style="width: 100%; margin-top: 1.5rem;">
                            Create Account
                        </button>

                        <!-- Provider Link -->
                        <p class="text-center mt-4">
                            Are you a service provider? <a href="/provider/register" style="color: var(--primary-color); font-weight: 600; text-decoration: none;">Sign up as a provider</a>
                        </p>

                        <!-- Already has account -->
                        <p class="text-center">
                            Already have an account? <a href="/login" style="color: var(--primary-color); font-weight: 600; text-decoration: none;">Login here</a>
                        </p>
                    </form>
                </div>
            </div>
        </div>
    </section>
</@l.layout>