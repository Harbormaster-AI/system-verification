using Microsoft.EntityFrameworkCore;

using recruitmentBackend.Domain;

namespace recruitmentBackend.Persistence;

public class ApplicationDbContext : DbContext
{
    public ApplicationDbContext(DbContextOptions<ApplicationDbContext> options)
        : base(options)
    {
    }

    public DbSet<Organization> Organizations => Set<Organization>();
    public DbSet<Department> Departments => Set<Department>();
    public DbSet<Recruiter> Recruiters => Set<Recruiter>();
    public DbSet<HiringManager> HiringManagers => Set<HiringManager>();
    public DbSet<Employee> Employees => Set<Employee>();
    public DbSet<Agency> Agencys => Set<Agency>();
    public DbSet<AgencyRecruiter> AgencyRecruiters => Set<AgencyRecruiter>();
    public DbSet<VendorAgreement> VendorAgreements => Set<VendorAgreement>();
    public DbSet<SourcingChannel> SourcingChannels => Set<SourcingChannel>();
    public DbSet<JobRequisition> JobRequisitions => Set<JobRequisition>();
    public DbSet<JobPosting> JobPostings => Set<JobPosting>();
    public DbSet<Candidate> Candidates => Set<Candidate>();
    public DbSet<Resume> Resumes => Set<Resume>();
    public DbSet<WorkExperience> WorkExperiences => Set<WorkExperience>();
    public DbSet<Education> Educations => Set<Education>();
    public DbSet<Certification> Certifications => Set<Certification>();
    public DbSet<Skill> Skills => Set<Skill>();
    public DbSet<Application> Applications => Set<Application>();
    public DbSet<ApplicationStageHistory> ApplicationStageHistorys => Set<ApplicationStageHistory>();
    public DbSet<Interview> Interviews => Set<Interview>();
    public DbSet<InterviewFeedback> InterviewFeedbacks => Set<InterviewFeedback>();
    public DbSet<Assessment> Assessments => Set<Assessment>();
    public DbSet<Offer> Offers => Set<Offer>();
    public DbSet<OfferApproval> OfferApprovals => Set<OfferApproval>();
    public DbSet<BackgroundCheck> BackgroundChecks => Set<BackgroundCheck>();
    public DbSet<Referral> Referrals => Set<Referral>();
    public DbSet<Communication> Communications => Set<Communication>();
    public DbSet<Employment> Employments => Set<Employment>();
    public DbSet<OnboardingTask> OnboardingTasks => Set<OnboardingTask>();

    protected override void OnModelCreating(ModelBuilder modelBuilder)
    {
        base.OnModelCreating(modelBuilder);


        // Organization has one or more Departments of type Department
        modelBuilder.Entity<Department>()
            .HasOne<Organization>()
            .WithMany(parent => parent.Departments)
            .HasForeignKey("Departments_Id");

        // Organization has one or more Recruiters of type Recruiter
        modelBuilder.Entity<Recruiter>()
            .HasOne<Organization>()
            .WithMany(parent => parent.Recruiters)
            .HasForeignKey("Recruiters_Id");

        // Organization has one or more HiringManagers of type HiringManager
        modelBuilder.Entity<HiringManager>()
            .HasOne<Organization>()
            .WithMany(parent => parent.HiringManagers)
            .HasForeignKey("HiringManagers_Id");

        // Organization has one or more SourcingChannels of type SourcingChannel
        modelBuilder.Entity<SourcingChannel>()
            .HasOne<Organization>()
            .WithMany(parent => parent.SourcingChannels)
            .HasForeignKey("SourcingChannels_Id");

        // Organization has one or more VendorAgreements of type VendorAgreement
        modelBuilder.Entity<VendorAgreement>()
            .HasOne<Organization>()
            .WithMany(parent => parent.VendorAgreements)
            .HasForeignKey("VendorAgreements_Id");

        // Organization has one or more JobRequisitions of type JobRequisition
        modelBuilder.Entity<JobRequisition>()
            .HasOne<Organization>()
            .WithMany(parent => parent.JobRequisitions)
            .HasForeignKey("JobRequisitions_Id");

        // Department has one Organization of type Organization
        modelBuilder.Entity<Department>()
            .HasOne(x => x.Organization)
            .WithMany()
            .HasForeignKey("Organization_Id");


        // Department has one or more HiringManagers of type HiringManager
        modelBuilder.Entity<HiringManager>()
            .HasOne<Department>()
            .WithMany(parent => parent.HiringManagers)
            .HasForeignKey("HiringManagers_Id");

        // Department has one or more Recruiters of type Recruiter
        modelBuilder.Entity<Recruiter>()
            .HasOne<Department>()
            .WithMany(parent => parent.Recruiters)
            .HasForeignKey("Recruiters_Id");

        // Department has one or more Employees of type Employee
        modelBuilder.Entity<Employee>()
            .HasOne<Department>()
            .WithMany(parent => parent.Employees)
            .HasForeignKey("Employees_Id");

        // Department has one or more JobRequisitions of type JobRequisition
        modelBuilder.Entity<JobRequisition>()
            .HasOne<Department>()
            .WithMany(parent => parent.JobRequisitions)
            .HasForeignKey("JobRequisitions_Id");

        // Recruiter has one Organization of type Organization
        modelBuilder.Entity<Recruiter>()
            .HasOne(x => x.Organization)
            .WithMany()
            .HasForeignKey("Organization_Id");

        // Recruiter has one Department of type Department
        modelBuilder.Entity<Recruiter>()
            .HasOne(x => x.Department)
            .WithMany()
            .HasForeignKey("Department_Id");


        // Recruiter has one or more ManagedRequisitions of type JobRequisition
        modelBuilder.Entity<JobRequisition>()
            .HasOne<Recruiter>()
            .WithMany(parent => parent.ManagedRequisitions)
            .HasForeignKey("ManagedRequisitions_Id");

        // Recruiter has one or more OwnedApplications of type Application
        modelBuilder.Entity<Application>()
            .HasOne<Recruiter>()
            .WithMany(parent => parent.OwnedApplications)
            .HasForeignKey("OwnedApplications_Id");

        // Recruiter has one or more Communications of type Communication
        modelBuilder.Entity<Communication>()
            .HasOne<Recruiter>()
            .WithMany(parent => parent.Communications)
            .HasForeignKey("Communications_Id");

        // HiringManager has one Organization of type Organization
        modelBuilder.Entity<HiringManager>()
            .HasOne(x => x.Organization)
            .WithMany()
            .HasForeignKey("Organization_Id");

        // HiringManager has one Department of type Department
        modelBuilder.Entity<HiringManager>()
            .HasOne(x => x.Department)
            .WithMany()
            .HasForeignKey("Department_Id");


        // HiringManager has one or more JobRequisitions of type JobRequisition
        modelBuilder.Entity<JobRequisition>()
            .HasOne<HiringManager>()
            .WithMany(parent => parent.JobRequisitions)
            .HasForeignKey("JobRequisitions_Id");

        // Employee has one Organization of type Organization
        modelBuilder.Entity<Employee>()
            .HasOne(x => x.Organization)
            .WithMany()
            .HasForeignKey("Organization_Id");

        // Employee has one Department of type Department
        modelBuilder.Entity<Employee>()
            .HasOne(x => x.Department)
            .WithMany()
            .HasForeignKey("Department_Id");


        // Employee has one or more InterviewFeedbacks of type InterviewFeedback
        modelBuilder.Entity<InterviewFeedback>()
            .HasOne<Employee>()
            .WithMany(parent => parent.InterviewFeedbacks)
            .HasForeignKey("InterviewFeedbacks_Id");

        // Employee has one or more ReferralsMade of type Referral
        modelBuilder.Entity<Referral>()
            .HasOne<Employee>()
            .WithMany(parent => parent.ReferralsMade)
            .HasForeignKey("ReferralsMade_Id");

        // Employee has one or more OfferApprovals of type OfferApproval
        modelBuilder.Entity<OfferApproval>()
            .HasOne<Employee>()
            .WithMany(parent => parent.OfferApprovals)
            .HasForeignKey("OfferApprovals_Id");


        // Agency has one or more Recruiters of type AgencyRecruiter
        modelBuilder.Entity<AgencyRecruiter>()
            .HasOne<Agency>()
            .WithMany(parent => parent.Recruiters)
            .HasForeignKey("Recruiters_Id");

        // Agency has one or more VendorAgreements of type VendorAgreement
        modelBuilder.Entity<VendorAgreement>()
            .HasOne<Agency>()
            .WithMany(parent => parent.VendorAgreements)
            .HasForeignKey("VendorAgreements_Id");

        // Agency has one or more BackgroundChecks of type BackgroundCheck
        modelBuilder.Entity<BackgroundCheck>()
            .HasOne<Agency>()
            .WithMany(parent => parent.BackgroundChecks)
            .HasForeignKey("BackgroundChecks_Id");

        // AgencyRecruiter has one Agency of type Agency
        modelBuilder.Entity<AgencyRecruiter>()
            .HasOne(x => x.Agency)
            .WithMany()
            .HasForeignKey("Agency_Id");


        // AgencyRecruiter has one or more SubmittedApplications of type Application
        modelBuilder.Entity<Application>()
            .HasOne<AgencyRecruiter>()
            .WithMany(parent => parent.SubmittedApplications)
            .HasForeignKey("SubmittedApplications_Id");

        // AgencyRecruiter has one or more Referrals of type Referral
        modelBuilder.Entity<Referral>()
            .HasOne<AgencyRecruiter>()
            .WithMany(parent => parent.Referrals)
            .HasForeignKey("Referrals_Id");

        // VendorAgreement has one Organization of type Organization
        modelBuilder.Entity<VendorAgreement>()
            .HasOne(x => x.Organization)
            .WithMany()
            .HasForeignKey("Organization_Id");

        // VendorAgreement has one Agency of type Agency
        modelBuilder.Entity<VendorAgreement>()
            .HasOne(x => x.Agency)
            .WithMany()
            .HasForeignKey("Agency_Id");


        // SourcingChannel has one Organization of type Organization
        modelBuilder.Entity<SourcingChannel>()
            .HasOne(x => x.Organization)
            .WithMany()
            .HasForeignKey("Organization_Id");


        // SourcingChannel has one or more JobPostings of type JobPosting
        modelBuilder.Entity<JobPosting>()
            .HasOne<SourcingChannel>()
            .WithMany(parent => parent.JobPostings)
            .HasForeignKey("JobPostings_Id");

        // JobRequisition has one Organization of type Organization
        modelBuilder.Entity<JobRequisition>()
            .HasOne(x => x.Organization)
            .WithMany()
            .HasForeignKey("Organization_Id");

        // JobRequisition has one Department of type Department
        modelBuilder.Entity<JobRequisition>()
            .HasOne(x => x.Department)
            .WithMany()
            .HasForeignKey("Department_Id");

        // JobRequisition has one HiringManager of type HiringManager
        modelBuilder.Entity<JobRequisition>()
            .HasOne(x => x.HiringManager)
            .WithMany()
            .HasForeignKey("HiringManager_Id");

        // JobRequisition has one Recruiter of type Recruiter
        modelBuilder.Entity<JobRequisition>()
            .HasOne(x => x.Recruiter)
            .WithMany()
            .HasForeignKey("Recruiter_Id");


        // JobRequisition has one or more JobPostings of type JobPosting
        modelBuilder.Entity<JobPosting>()
            .HasOne<JobRequisition>()
            .WithMany(parent => parent.JobPostings)
            .HasForeignKey("JobPostings_Id");

        // JobRequisition has one or more Applications of type Application
        modelBuilder.Entity<Application>()
            .HasOne<JobRequisition>()
            .WithMany(parent => parent.Applications)
            .HasForeignKey("Applications_Id");

        // JobPosting has one Requisition of type JobRequisition
        modelBuilder.Entity<JobPosting>()
            .HasOne(x => x.Requisition)
            .WithMany()
            .HasForeignKey("Requisition_Id");


        // JobPosting has one or more Channels of type SourcingChannel
        modelBuilder.Entity<SourcingChannel>()
            .HasOne<JobPosting>()
            .WithMany(parent => parent.Channels)
            .HasForeignKey("Channels_Id");

        // JobPosting has one or more Applications of type Application
        modelBuilder.Entity<Application>()
            .HasOne<JobPosting>()
            .WithMany(parent => parent.Applications)
            .HasForeignKey("Applications_Id");


        // Candidate has one or more Applications of type Application
        modelBuilder.Entity<Application>()
            .HasOne<Candidate>()
            .WithMany(parent => parent.Applications)
            .HasForeignKey("Applications_Id");

        // Candidate has one or more Resumes of type Resume
        modelBuilder.Entity<Resume>()
            .HasOne<Candidate>()
            .WithMany(parent => parent.Resumes)
            .HasForeignKey("Resumes_Id");

        // Candidate has one or more Referrals of type Referral
        modelBuilder.Entity<Referral>()
            .HasOne<Candidate>()
            .WithMany(parent => parent.Referrals)
            .HasForeignKey("Referrals_Id");

        // Candidate has one or more Communications of type Communication
        modelBuilder.Entity<Communication>()
            .HasOne<Candidate>()
            .WithMany(parent => parent.Communications)
            .HasForeignKey("Communications_Id");

        // Resume has one Candidate of type Candidate
        modelBuilder.Entity<Resume>()
            .HasOne(x => x.Candidate)
            .WithMany()
            .HasForeignKey("Candidate_Id");


        // Resume has one or more Experiences of type WorkExperience
        modelBuilder.Entity<WorkExperience>()
            .HasOne<Resume>()
            .WithMany(parent => parent.Experiences)
            .HasForeignKey("Experiences_Id");

        // Resume has one or more Educations of type Education
        modelBuilder.Entity<Education>()
            .HasOne<Resume>()
            .WithMany(parent => parent.Educations)
            .HasForeignKey("Educations_Id");

        // Resume has one or more Certifications of type Certification
        modelBuilder.Entity<Certification>()
            .HasOne<Resume>()
            .WithMany(parent => parent.Certifications)
            .HasForeignKey("Certifications_Id");

        // Resume has one or more Skills of type Skill
        modelBuilder.Entity<Skill>()
            .HasOne<Resume>()
            .WithMany(parent => parent.Skills)
            .HasForeignKey("Skills_Id");

        // WorkExperience has one Resume of type Resume
        modelBuilder.Entity<WorkExperience>()
            .HasOne(x => x.Resume)
            .WithMany()
            .HasForeignKey("Resume_Id");


        // Education has one Resume of type Resume
        modelBuilder.Entity<Education>()
            .HasOne(x => x.Resume)
            .WithMany()
            .HasForeignKey("Resume_Id");


        // Certification has one Resume of type Resume
        modelBuilder.Entity<Certification>()
            .HasOne(x => x.Resume)
            .WithMany()
            .HasForeignKey("Resume_Id");



        // Skill has one or more Resumes of type Resume
        modelBuilder.Entity<Resume>()
            .HasOne<Skill>()
            .WithMany(parent => parent.Resumes)
            .HasForeignKey("Resumes_Id");

        // Application has one Candidate of type Candidate
        modelBuilder.Entity<Application>()
            .HasOne(x => x.Candidate)
            .WithMany()
            .HasForeignKey("Candidate_Id");

        // Application has one Requisition of type JobRequisition
        modelBuilder.Entity<Application>()
            .HasOne(x => x.Requisition)
            .WithMany()
            .HasForeignKey("Requisition_Id");

        // Application has one JobPosting of type JobPosting
        modelBuilder.Entity<Application>()
            .HasOne(x => x.JobPosting)
            .WithMany()
            .HasForeignKey("JobPosting_Id");

        // Application has one Recruiter of type Recruiter
        modelBuilder.Entity<Application>()
            .HasOne(x => x.Recruiter)
            .WithMany()
            .HasForeignKey("Recruiter_Id");

        // Application has one AgencyRecruiter of type AgencyRecruiter
        modelBuilder.Entity<Application>()
            .HasOne(x => x.AgencyRecruiter)
            .WithMany()
            .HasForeignKey("AgencyRecruiter_Id");

        // Application has one Resume of type Resume
        modelBuilder.Entity<Application>()
            .HasOne(x => x.Resume)
            .WithMany()
            .HasForeignKey("Resume_Id");

        // Application has one Offer of type Offer
        modelBuilder.Entity<Application>()
            .HasOne(x => x.Offer)
            .WithMany()
            .HasForeignKey("Offer_Id");


        // Application has one or more Interviews of type Interview
        modelBuilder.Entity<Interview>()
            .HasOne<Application>()
            .WithMany(parent => parent.Interviews)
            .HasForeignKey("Interviews_Id");

        // Application has one or more Assessments of type Assessment
        modelBuilder.Entity<Assessment>()
            .HasOne<Application>()
            .WithMany(parent => parent.Assessments)
            .HasForeignKey("Assessments_Id");

        // Application has one or more BackgroundChecks of type BackgroundCheck
        modelBuilder.Entity<BackgroundCheck>()
            .HasOne<Application>()
            .WithMany(parent => parent.BackgroundChecks)
            .HasForeignKey("BackgroundChecks_Id");

        // Application has one or more StageHistory of type ApplicationStageHistory
        modelBuilder.Entity<ApplicationStageHistory>()
            .HasOne<Application>()
            .WithMany(parent => parent.StageHistory)
            .HasForeignKey("StageHistory_Id");

        // Application has one or more Communications of type Communication
        modelBuilder.Entity<Communication>()
            .HasOne<Application>()
            .WithMany(parent => parent.Communications)
            .HasForeignKey("Communications_Id");

        // ApplicationStageHistory has one Application of type Application
        modelBuilder.Entity<ApplicationStageHistory>()
            .HasOne(x => x.Application)
            .WithMany()
            .HasForeignKey("Application_Id");


        // Interview has one Application of type Application
        modelBuilder.Entity<Interview>()
            .HasOne(x => x.Application)
            .WithMany()
            .HasForeignKey("Application_Id");


        // Interview has one or more Interviewers of type Employee
        modelBuilder.Entity<Employee>()
            .HasOne<Interview>()
            .WithMany(parent => parent.Interviewers)
            .HasForeignKey("Interviewers_Id");

        // Interview has one or more Feedback of type InterviewFeedback
        modelBuilder.Entity<InterviewFeedback>()
            .HasOne<Interview>()
            .WithMany(parent => parent.Feedback)
            .HasForeignKey("Feedback_Id");

        // InterviewFeedback has one Interview of type Interview
        modelBuilder.Entity<InterviewFeedback>()
            .HasOne(x => x.Interview)
            .WithMany()
            .HasForeignKey("Interview_Id");

        // InterviewFeedback has one Interviewer of type Employee
        modelBuilder.Entity<InterviewFeedback>()
            .HasOne(x => x.Interviewer)
            .WithMany()
            .HasForeignKey("Interviewer_Id");


        // Assessment has one Application of type Application
        modelBuilder.Entity<Assessment>()
            .HasOne(x => x.Application)
            .WithMany()
            .HasForeignKey("Application_Id");


        // Offer has one Application of type Application
        modelBuilder.Entity<Offer>()
            .HasOne(x => x.Application)
            .WithMany()
            .HasForeignKey("Application_Id");


        // Offer has one or more Approvals of type OfferApproval
        modelBuilder.Entity<OfferApproval>()
            .HasOne<Offer>()
            .WithMany(parent => parent.Approvals)
            .HasForeignKey("Approvals_Id");

        // OfferApproval has one Offer of type Offer
        modelBuilder.Entity<OfferApproval>()
            .HasOne(x => x.Offer)
            .WithMany()
            .HasForeignKey("Offer_Id");

        // OfferApproval has one Approver of type Employee
        modelBuilder.Entity<OfferApproval>()
            .HasOne(x => x.Approver)
            .WithMany()
            .HasForeignKey("Approver_Id");


        // BackgroundCheck has one Application of type Application
        modelBuilder.Entity<BackgroundCheck>()
            .HasOne(x => x.Application)
            .WithMany()
            .HasForeignKey("Application_Id");

        // BackgroundCheck has one Agency of type Agency
        modelBuilder.Entity<BackgroundCheck>()
            .HasOne(x => x.Agency)
            .WithMany()
            .HasForeignKey("Agency_Id");


        // Referral has one Candidate of type Candidate
        modelBuilder.Entity<Referral>()
            .HasOne(x => x.Candidate)
            .WithMany()
            .HasForeignKey("Candidate_Id");

        // Referral has one ReferrerEmployee of type Employee
        modelBuilder.Entity<Referral>()
            .HasOne(x => x.ReferrerEmployee)
            .WithMany()
            .HasForeignKey("ReferrerEmployee_Id");

        // Referral has one ReferrerAgencyRecruiter of type AgencyRecruiter
        modelBuilder.Entity<Referral>()
            .HasOne(x => x.ReferrerAgencyRecruiter)
            .WithMany()
            .HasForeignKey("ReferrerAgencyRecruiter_Id");


        // Communication has one Application of type Application
        modelBuilder.Entity<Communication>()
            .HasOne(x => x.Application)
            .WithMany()
            .HasForeignKey("Application_Id");

        // Communication has one SenderRecruiter of type Recruiter
        modelBuilder.Entity<Communication>()
            .HasOne(x => x.SenderRecruiter)
            .WithMany()
            .HasForeignKey("SenderRecruiter_Id");

        // Communication has one RecipientCandidate of type Candidate
        modelBuilder.Entity<Communication>()
            .HasOne(x => x.RecipientCandidate)
            .WithMany()
            .HasForeignKey("RecipientCandidate_Id");


        // Employment has one Offer of type Offer
        modelBuilder.Entity<Employment>()
            .HasOne(x => x.Offer)
            .WithMany()
            .HasForeignKey("Offer_Id");

        // Employment has one Candidate of type Candidate
        modelBuilder.Entity<Employment>()
            .HasOne(x => x.Candidate)
            .WithMany()
            .HasForeignKey("Candidate_Id");

        // Employment has one Organization of type Organization
        modelBuilder.Entity<Employment>()
            .HasOne(x => x.Organization)
            .WithMany()
            .HasForeignKey("Organization_Id");

        // Employment has one Department of type Department
        modelBuilder.Entity<Employment>()
            .HasOne(x => x.Department)
            .WithMany()
            .HasForeignKey("Department_Id");


        // OnboardingTask has one Employment of type Employment
        modelBuilder.Entity<OnboardingTask>()
            .HasOne(x => x.Employment)
            .WithMany()
            .HasForeignKey("Employment_Id");

        // OnboardingTask has one AssigneeCandidate of type Candidate
        modelBuilder.Entity<OnboardingTask>()
            .HasOne(x => x.AssigneeCandidate)
            .WithMany()
            .HasForeignKey("AssigneeCandidate_Id");

        // OnboardingTask has one AssigneeRecruiter of type Recruiter
        modelBuilder.Entity<OnboardingTask>()
            .HasOne(x => x.AssigneeRecruiter)
            .WithMany()
            .HasForeignKey("AssigneeRecruiter_Id");

        // OnboardingTask has one RelatedOffer of type Offer
        modelBuilder.Entity<OnboardingTask>()
            .HasOne(x => x.RelatedOffer)
            .WithMany()
            .HasForeignKey("RelatedOffer_Id");


    }

    protected virtual void ValidateEntities()
    {
        foreach (var entry in ChangeTracker.Entries())
        {
            if (entry.State == EntityState.Added ||
                entry.State == EntityState.Modified)
            {
                EntityValidator.Validate(entry.Entity);
            }
        }
    }

    public override int SaveChanges(
        bool acceptAllChangesOnSuccess)
    {
        ValidateEntities();

        return base.SaveChanges(acceptAllChangesOnSuccess);
    }

    public override Task<int> SaveChangesAsync(
        bool acceptAllChangesOnSuccess,
        CancellationToken cancellationToken = default)
    {
        ValidateEntities();

        return base.SaveChangesAsync(
            acceptAllChangesOnSuccess,
            cancellationToken
        );
    }

}
