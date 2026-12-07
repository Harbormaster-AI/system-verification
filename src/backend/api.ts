import {
    Organization,
    Department,
    Recruiter,
    HiringManager,
    Employee,
    Agency,
    AgencyRecruiter,
    VendorAgreement,
    SourcingChannel,
    JobRequisition,
    JobPosting,
    Candidate,
    Resume,
    WorkExperience,
    Education,
    Certification,
    Skill,
    Application,
    ApplicationStageHistory,
    Interview,
    InterviewFeedback,
    Assessment,
    Offer,
    OfferApproval,
    BackgroundCheck,
    Referral,
    Communication,
    Employment,
    OnboardingTask,
} from "./types.js";

export interface PaginationOptions {
    pageSize?: number;
    after?: string;
}

export interface BackendAPI {
    // -----------------------------------------
    // Organization interface
    // -----------------------------------------
    organization: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Organization | null>;
        findAll(options?: PaginationOptions): Promise<Organization[]>;
        add(input: Organization): Promise<Organization>;
        update(input: Organization): Promise<Organization>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------


        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getDepartments(parentId: string): Promise<Department[]>;
        addToDepartments(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromDepartments(parentId: string,childIds: string[]): Promise<Boolean>;

        getRecruiters(parentId: string): Promise<Recruiter[]>;
        addToRecruiters(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromRecruiters(parentId: string,childIds: string[]): Promise<Boolean>;

        getHiringManagers(parentId: string): Promise<HiringManager[]>;
        addToHiringManagers(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromHiringManagers(parentId: string,childIds: string[]): Promise<Boolean>;

        getSourcingChannels(parentId: string): Promise<SourcingChannel[]>;
        addToSourcingChannels(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromSourcingChannels(parentId: string,childIds: string[]): Promise<Boolean>;

        getVendorAgreements(parentId: string): Promise<VendorAgreement[]>;
        addToVendorAgreements(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromVendorAgreements(parentId: string,childIds: string[]): Promise<Boolean>;

        getJobRequisitions(parentId: string): Promise<JobRequisition[]>;
        addToJobRequisitions(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromJobRequisitions(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // Department interface
    // -----------------------------------------
    department: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Department | null>;
        findAll(options?: PaginationOptions): Promise<Department[]>;
        add(input: Department): Promise<Department>;
        update(input: Department): Promise<Department>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getOrganization(parentId: string): Promise<Organization | null>;
        assignOrganization(parentId: string,childId: string): Promise<Boolean>;
        unassignOrganization(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getHiringManagers(parentId: string): Promise<HiringManager[]>;
        addToHiringManagers(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromHiringManagers(parentId: string,childIds: string[]): Promise<Boolean>;

        getRecruiters(parentId: string): Promise<Recruiter[]>;
        addToRecruiters(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromRecruiters(parentId: string,childIds: string[]): Promise<Boolean>;

        getEmployees(parentId: string): Promise<Employee[]>;
        addToEmployees(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromEmployees(parentId: string,childIds: string[]): Promise<Boolean>;

        getJobRequisitions(parentId: string): Promise<JobRequisition[]>;
        addToJobRequisitions(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromJobRequisitions(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // Recruiter interface
    // -----------------------------------------
    recruiter: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Recruiter | null>;
        findAll(options?: PaginationOptions): Promise<Recruiter[]>;
        add(input: Recruiter): Promise<Recruiter>;
        update(input: Recruiter): Promise<Recruiter>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getOrganization(parentId: string): Promise<Organization | null>;
        assignOrganization(parentId: string,childId: string): Promise<Boolean>;
        unassignOrganization(parentId: string,childId: string): Promise<Boolean>;
        getDepartment(parentId: string): Promise<Department | null>;
        assignDepartment(parentId: string,childId: string): Promise<Boolean>;
        unassignDepartment(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getManagedRequisitions(parentId: string): Promise<JobRequisition[]>;
        addToManagedRequisitions(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromManagedRequisitions(parentId: string,childIds: string[]): Promise<Boolean>;

        getOwnedApplications(parentId: string): Promise<Application[]>;
        addToOwnedApplications(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromOwnedApplications(parentId: string,childIds: string[]): Promise<Boolean>;

        getCommunications(parentId: string): Promise<Communication[]>;
        addToCommunications(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromCommunications(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // HiringManager interface
    // -----------------------------------------
    hiringManager: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<HiringManager | null>;
        findAll(options?: PaginationOptions): Promise<HiringManager[]>;
        add(input: HiringManager): Promise<HiringManager>;
        update(input: HiringManager): Promise<HiringManager>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getOrganization(parentId: string): Promise<Organization | null>;
        assignOrganization(parentId: string,childId: string): Promise<Boolean>;
        unassignOrganization(parentId: string,childId: string): Promise<Boolean>;
        getDepartment(parentId: string): Promise<Department | null>;
        assignDepartment(parentId: string,childId: string): Promise<Boolean>;
        unassignDepartment(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getJobRequisitions(parentId: string): Promise<JobRequisition[]>;
        addToJobRequisitions(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromJobRequisitions(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // Employee interface
    // -----------------------------------------
    employee: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Employee | null>;
        findAll(options?: PaginationOptions): Promise<Employee[]>;
        add(input: Employee): Promise<Employee>;
        update(input: Employee): Promise<Employee>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getOrganization(parentId: string): Promise<Organization | null>;
        assignOrganization(parentId: string,childId: string): Promise<Boolean>;
        unassignOrganization(parentId: string,childId: string): Promise<Boolean>;
        getDepartment(parentId: string): Promise<Department | null>;
        assignDepartment(parentId: string,childId: string): Promise<Boolean>;
        unassignDepartment(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getInterviewFeedbacks(parentId: string): Promise<InterviewFeedback[]>;
        addToInterviewFeedbacks(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromInterviewFeedbacks(parentId: string,childIds: string[]): Promise<Boolean>;

        getReferralsMade(parentId: string): Promise<Referral[]>;
        addToReferralsMade(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromReferralsMade(parentId: string,childIds: string[]): Promise<Boolean>;

        getOfferApprovals(parentId: string): Promise<OfferApproval[]>;
        addToOfferApprovals(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromOfferApprovals(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // Agency interface
    // -----------------------------------------
    agency: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Agency | null>;
        findAll(options?: PaginationOptions): Promise<Agency[]>;
        add(input: Agency): Promise<Agency>;
        update(input: Agency): Promise<Agency>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------


        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getRecruiters(parentId: string): Promise<AgencyRecruiter[]>;
        addToRecruiters(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromRecruiters(parentId: string,childIds: string[]): Promise<Boolean>;

        getVendorAgreements(parentId: string): Promise<VendorAgreement[]>;
        addToVendorAgreements(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromVendorAgreements(parentId: string,childIds: string[]): Promise<Boolean>;

        getBackgroundChecks(parentId: string): Promise<BackgroundCheck[]>;
        addToBackgroundChecks(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromBackgroundChecks(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // AgencyRecruiter interface
    // -----------------------------------------
    agencyRecruiter: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<AgencyRecruiter | null>;
        findAll(options?: PaginationOptions): Promise<AgencyRecruiter[]>;
        add(input: AgencyRecruiter): Promise<AgencyRecruiter>;
        update(input: AgencyRecruiter): Promise<AgencyRecruiter>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getAgency(parentId: string): Promise<Agency | null>;
        assignAgency(parentId: string,childId: string): Promise<Boolean>;
        unassignAgency(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getSubmittedApplications(parentId: string): Promise<Application[]>;
        addToSubmittedApplications(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromSubmittedApplications(parentId: string,childIds: string[]): Promise<Boolean>;

        getReferrals(parentId: string): Promise<Referral[]>;
        addToReferrals(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromReferrals(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // VendorAgreement interface
    // -----------------------------------------
    vendorAgreement: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<VendorAgreement | null>;
        findAll(options?: PaginationOptions): Promise<VendorAgreement[]>;
        add(input: VendorAgreement): Promise<VendorAgreement>;
        update(input: VendorAgreement): Promise<VendorAgreement>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getOrganization(parentId: string): Promise<Organization | null>;
        assignOrganization(parentId: string,childId: string): Promise<Boolean>;
        unassignOrganization(parentId: string,childId: string): Promise<Boolean>;
        getAgency(parentId: string): Promise<Agency | null>;
        assignAgency(parentId: string,childId: string): Promise<Boolean>;
        unassignAgency(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
    };
    // -----------------------------------------
    // SourcingChannel interface
    // -----------------------------------------
    sourcingChannel: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<SourcingChannel | null>;
        findAll(options?: PaginationOptions): Promise<SourcingChannel[]>;
        add(input: SourcingChannel): Promise<SourcingChannel>;
        update(input: SourcingChannel): Promise<SourcingChannel>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getOrganization(parentId: string): Promise<Organization | null>;
        assignOrganization(parentId: string,childId: string): Promise<Boolean>;
        unassignOrganization(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getJobPostings(parentId: string): Promise<JobPosting[]>;
        addToJobPostings(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromJobPostings(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // JobRequisition interface
    // -----------------------------------------
    jobRequisition: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<JobRequisition | null>;
        findAll(options?: PaginationOptions): Promise<JobRequisition[]>;
        add(input: JobRequisition): Promise<JobRequisition>;
        update(input: JobRequisition): Promise<JobRequisition>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getOrganization(parentId: string): Promise<Organization | null>;
        assignOrganization(parentId: string,childId: string): Promise<Boolean>;
        unassignOrganization(parentId: string,childId: string): Promise<Boolean>;
        getDepartment(parentId: string): Promise<Department | null>;
        assignDepartment(parentId: string,childId: string): Promise<Boolean>;
        unassignDepartment(parentId: string,childId: string): Promise<Boolean>;
        getHiringManager(parentId: string): Promise<HiringManager | null>;
        assignHiringManager(parentId: string,childId: string): Promise<Boolean>;
        unassignHiringManager(parentId: string,childId: string): Promise<Boolean>;
        getRecruiter(parentId: string): Promise<Recruiter | null>;
        assignRecruiter(parentId: string,childId: string): Promise<Boolean>;
        unassignRecruiter(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getJobPostings(parentId: string): Promise<JobPosting[]>;
        addToJobPostings(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromJobPostings(parentId: string,childIds: string[]): Promise<Boolean>;

        getApplications(parentId: string): Promise<Application[]>;
        addToApplications(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromApplications(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // JobPosting interface
    // -----------------------------------------
    jobPosting: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<JobPosting | null>;
        findAll(options?: PaginationOptions): Promise<JobPosting[]>;
        add(input: JobPosting): Promise<JobPosting>;
        update(input: JobPosting): Promise<JobPosting>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getRequisition(parentId: string): Promise<JobRequisition | null>;
        assignRequisition(parentId: string,childId: string): Promise<Boolean>;
        unassignRequisition(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getChannels(parentId: string): Promise<SourcingChannel[]>;
        addToChannels(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromChannels(parentId: string,childIds: string[]): Promise<Boolean>;

        getApplications(parentId: string): Promise<Application[]>;
        addToApplications(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromApplications(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // Candidate interface
    // -----------------------------------------
    candidate: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Candidate | null>;
        findAll(options?: PaginationOptions): Promise<Candidate[]>;
        add(input: Candidate): Promise<Candidate>;
        update(input: Candidate): Promise<Candidate>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------


        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getApplications(parentId: string): Promise<Application[]>;
        addToApplications(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromApplications(parentId: string,childIds: string[]): Promise<Boolean>;

        getResumes(parentId: string): Promise<Resume[]>;
        addToResumes(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromResumes(parentId: string,childIds: string[]): Promise<Boolean>;

        getReferrals(parentId: string): Promise<Referral[]>;
        addToReferrals(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromReferrals(parentId: string,childIds: string[]): Promise<Boolean>;

        getCommunications(parentId: string): Promise<Communication[]>;
        addToCommunications(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromCommunications(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // Resume interface
    // -----------------------------------------
    resume: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Resume | null>;
        findAll(options?: PaginationOptions): Promise<Resume[]>;
        add(input: Resume): Promise<Resume>;
        update(input: Resume): Promise<Resume>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getCandidate(parentId: string): Promise<Candidate | null>;
        assignCandidate(parentId: string,childId: string): Promise<Boolean>;
        unassignCandidate(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getExperiences(parentId: string): Promise<WorkExperience[]>;
        addToExperiences(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromExperiences(parentId: string,childIds: string[]): Promise<Boolean>;

        getEducations(parentId: string): Promise<Education[]>;
        addToEducations(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromEducations(parentId: string,childIds: string[]): Promise<Boolean>;

        getCertifications(parentId: string): Promise<Certification[]>;
        addToCertifications(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromCertifications(parentId: string,childIds: string[]): Promise<Boolean>;

        getSkills(parentId: string): Promise<Skill[]>;
        addToSkills(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromSkills(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // WorkExperience interface
    // -----------------------------------------
    workExperience: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<WorkExperience | null>;
        findAll(options?: PaginationOptions): Promise<WorkExperience[]>;
        add(input: WorkExperience): Promise<WorkExperience>;
        update(input: WorkExperience): Promise<WorkExperience>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getResume(parentId: string): Promise<Resume | null>;
        assignResume(parentId: string,childId: string): Promise<Boolean>;
        unassignResume(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
    };
    // -----------------------------------------
    // Education interface
    // -----------------------------------------
    education: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Education | null>;
        findAll(options?: PaginationOptions): Promise<Education[]>;
        add(input: Education): Promise<Education>;
        update(input: Education): Promise<Education>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getResume(parentId: string): Promise<Resume | null>;
        assignResume(parentId: string,childId: string): Promise<Boolean>;
        unassignResume(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
    };
    // -----------------------------------------
    // Certification interface
    // -----------------------------------------
    certification: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Certification | null>;
        findAll(options?: PaginationOptions): Promise<Certification[]>;
        add(input: Certification): Promise<Certification>;
        update(input: Certification): Promise<Certification>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getResume(parentId: string): Promise<Resume | null>;
        assignResume(parentId: string,childId: string): Promise<Boolean>;
        unassignResume(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
    };
    // -----------------------------------------
    // Skill interface
    // -----------------------------------------
    skill: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Skill | null>;
        findAll(options?: PaginationOptions): Promise<Skill[]>;
        add(input: Skill): Promise<Skill>;
        update(input: Skill): Promise<Skill>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------


        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getResumes(parentId: string): Promise<Resume[]>;
        addToResumes(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromResumes(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // Application interface
    // -----------------------------------------
    application: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Application | null>;
        findAll(options?: PaginationOptions): Promise<Application[]>;
        add(input: Application): Promise<Application>;
        update(input: Application): Promise<Application>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getCandidate(parentId: string): Promise<Candidate | null>;
        assignCandidate(parentId: string,childId: string): Promise<Boolean>;
        unassignCandidate(parentId: string,childId: string): Promise<Boolean>;
        getRequisition(parentId: string): Promise<JobRequisition | null>;
        assignRequisition(parentId: string,childId: string): Promise<Boolean>;
        unassignRequisition(parentId: string,childId: string): Promise<Boolean>;
        getJobPosting(parentId: string): Promise<JobPosting | null>;
        assignJobPosting(parentId: string,childId: string): Promise<Boolean>;
        unassignJobPosting(parentId: string,childId: string): Promise<Boolean>;
        getRecruiter(parentId: string): Promise<Recruiter | null>;
        assignRecruiter(parentId: string,childId: string): Promise<Boolean>;
        unassignRecruiter(parentId: string,childId: string): Promise<Boolean>;
        getAgencyRecruiter(parentId: string): Promise<AgencyRecruiter | null>;
        assignAgencyRecruiter(parentId: string,childId: string): Promise<Boolean>;
        unassignAgencyRecruiter(parentId: string,childId: string): Promise<Boolean>;
        getResume(parentId: string): Promise<Resume | null>;
        assignResume(parentId: string,childId: string): Promise<Boolean>;
        unassignResume(parentId: string,childId: string): Promise<Boolean>;
        getOffer(parentId: string): Promise<Offer | null>;
        assignOffer(parentId: string,childId: string): Promise<Boolean>;
        unassignOffer(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getInterviews(parentId: string): Promise<Interview[]>;
        addToInterviews(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromInterviews(parentId: string,childIds: string[]): Promise<Boolean>;

        getAssessments(parentId: string): Promise<Assessment[]>;
        addToAssessments(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromAssessments(parentId: string,childIds: string[]): Promise<Boolean>;

        getBackgroundChecks(parentId: string): Promise<BackgroundCheck[]>;
        addToBackgroundChecks(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromBackgroundChecks(parentId: string,childIds: string[]): Promise<Boolean>;

        getStageHistory(parentId: string): Promise<ApplicationStageHistory[]>;
        addToStageHistory(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromStageHistory(parentId: string,childIds: string[]): Promise<Boolean>;

        getCommunications(parentId: string): Promise<Communication[]>;
        addToCommunications(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromCommunications(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // ApplicationStageHistory interface
    // -----------------------------------------
    applicationStageHistory: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<ApplicationStageHistory | null>;
        findAll(options?: PaginationOptions): Promise<ApplicationStageHistory[]>;
        add(input: ApplicationStageHistory): Promise<ApplicationStageHistory>;
        update(input: ApplicationStageHistory): Promise<ApplicationStageHistory>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getApplication(parentId: string): Promise<Application | null>;
        assignApplication(parentId: string,childId: string): Promise<Boolean>;
        unassignApplication(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
    };
    // -----------------------------------------
    // Interview interface
    // -----------------------------------------
    interview: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Interview | null>;
        findAll(options?: PaginationOptions): Promise<Interview[]>;
        add(input: Interview): Promise<Interview>;
        update(input: Interview): Promise<Interview>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getApplication(parentId: string): Promise<Application | null>;
        assignApplication(parentId: string,childId: string): Promise<Boolean>;
        unassignApplication(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getInterviewers(parentId: string): Promise<Employee[]>;
        addToInterviewers(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromInterviewers(parentId: string,childIds: string[]): Promise<Boolean>;

        getFeedback(parentId: string): Promise<InterviewFeedback[]>;
        addToFeedback(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromFeedback(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // InterviewFeedback interface
    // -----------------------------------------
    interviewFeedback: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<InterviewFeedback | null>;
        findAll(options?: PaginationOptions): Promise<InterviewFeedback[]>;
        add(input: InterviewFeedback): Promise<InterviewFeedback>;
        update(input: InterviewFeedback): Promise<InterviewFeedback>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getInterview(parentId: string): Promise<Interview | null>;
        assignInterview(parentId: string,childId: string): Promise<Boolean>;
        unassignInterview(parentId: string,childId: string): Promise<Boolean>;
        getInterviewer(parentId: string): Promise<Employee | null>;
        assignInterviewer(parentId: string,childId: string): Promise<Boolean>;
        unassignInterviewer(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
    };
    // -----------------------------------------
    // Assessment interface
    // -----------------------------------------
    assessment: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Assessment | null>;
        findAll(options?: PaginationOptions): Promise<Assessment[]>;
        add(input: Assessment): Promise<Assessment>;
        update(input: Assessment): Promise<Assessment>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getApplication(parentId: string): Promise<Application | null>;
        assignApplication(parentId: string,childId: string): Promise<Boolean>;
        unassignApplication(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
    };
    // -----------------------------------------
    // Offer interface
    // -----------------------------------------
    offer: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Offer | null>;
        findAll(options?: PaginationOptions): Promise<Offer[]>;
        add(input: Offer): Promise<Offer>;
        update(input: Offer): Promise<Offer>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getApplication(parentId: string): Promise<Application | null>;
        assignApplication(parentId: string,childId: string): Promise<Boolean>;
        unassignApplication(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
        getApprovals(parentId: string): Promise<OfferApproval[]>;
        addToApprovals(parentId: string,childIds: string[]): Promise<Boolean>;
        removeFromApprovals(parentId: string,childIds: string[]): Promise<Boolean>;

    };
    // -----------------------------------------
    // OfferApproval interface
    // -----------------------------------------
    offerApproval: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<OfferApproval | null>;
        findAll(options?: PaginationOptions): Promise<OfferApproval[]>;
        add(input: OfferApproval): Promise<OfferApproval>;
        update(input: OfferApproval): Promise<OfferApproval>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getOffer(parentId: string): Promise<Offer | null>;
        assignOffer(parentId: string,childId: string): Promise<Boolean>;
        unassignOffer(parentId: string,childId: string): Promise<Boolean>;
        getApprover(parentId: string): Promise<Employee | null>;
        assignApprover(parentId: string,childId: string): Promise<Boolean>;
        unassignApprover(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
    };
    // -----------------------------------------
    // BackgroundCheck interface
    // -----------------------------------------
    backgroundCheck: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<BackgroundCheck | null>;
        findAll(options?: PaginationOptions): Promise<BackgroundCheck[]>;
        add(input: BackgroundCheck): Promise<BackgroundCheck>;
        update(input: BackgroundCheck): Promise<BackgroundCheck>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getApplication(parentId: string): Promise<Application | null>;
        assignApplication(parentId: string,childId: string): Promise<Boolean>;
        unassignApplication(parentId: string,childId: string): Promise<Boolean>;
        getAgency(parentId: string): Promise<Agency | null>;
        assignAgency(parentId: string,childId: string): Promise<Boolean>;
        unassignAgency(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
    };
    // -----------------------------------------
    // Referral interface
    // -----------------------------------------
    referral: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Referral | null>;
        findAll(options?: PaginationOptions): Promise<Referral[]>;
        add(input: Referral): Promise<Referral>;
        update(input: Referral): Promise<Referral>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getCandidate(parentId: string): Promise<Candidate | null>;
        assignCandidate(parentId: string,childId: string): Promise<Boolean>;
        unassignCandidate(parentId: string,childId: string): Promise<Boolean>;
        getReferrerEmployee(parentId: string): Promise<Employee | null>;
        assignReferrerEmployee(parentId: string,childId: string): Promise<Boolean>;
        unassignReferrerEmployee(parentId: string,childId: string): Promise<Boolean>;
        getReferrerAgencyRecruiter(parentId: string): Promise<AgencyRecruiter | null>;
        assignReferrerAgencyRecruiter(parentId: string,childId: string): Promise<Boolean>;
        unassignReferrerAgencyRecruiter(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
    };
    // -----------------------------------------
    // Communication interface
    // -----------------------------------------
    communication: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Communication | null>;
        findAll(options?: PaginationOptions): Promise<Communication[]>;
        add(input: Communication): Promise<Communication>;
        update(input: Communication): Promise<Communication>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getApplication(parentId: string): Promise<Application | null>;
        assignApplication(parentId: string,childId: string): Promise<Boolean>;
        unassignApplication(parentId: string,childId: string): Promise<Boolean>;
        getSenderRecruiter(parentId: string): Promise<Recruiter | null>;
        assignSenderRecruiter(parentId: string,childId: string): Promise<Boolean>;
        unassignSenderRecruiter(parentId: string,childId: string): Promise<Boolean>;
        getRecipientCandidate(parentId: string): Promise<Candidate | null>;
        assignRecipientCandidate(parentId: string,childId: string): Promise<Boolean>;
        unassignRecipientCandidate(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
    };
    // -----------------------------------------
    // Employment interface
    // -----------------------------------------
    employment: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<Employment | null>;
        findAll(options?: PaginationOptions): Promise<Employment[]>;
        add(input: Employment): Promise<Employment>;
        update(input: Employment): Promise<Employment>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getOffer(parentId: string): Promise<Offer | null>;
        assignOffer(parentId: string,childId: string): Promise<Boolean>;
        unassignOffer(parentId: string,childId: string): Promise<Boolean>;
        getCandidate(parentId: string): Promise<Candidate | null>;
        assignCandidate(parentId: string,childId: string): Promise<Boolean>;
        unassignCandidate(parentId: string,childId: string): Promise<Boolean>;
        getOrganization(parentId: string): Promise<Organization | null>;
        assignOrganization(parentId: string,childId: string): Promise<Boolean>;
        unassignOrganization(parentId: string,childId: string): Promise<Boolean>;
        getDepartment(parentId: string): Promise<Department | null>;
        assignDepartment(parentId: string,childId: string): Promise<Boolean>;
        unassignDepartment(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
    };
    // -----------------------------------------
    // OnboardingTask interface
    // -----------------------------------------
    onboardingTask: {

        // -----------------------------------------
        // traditional
        // -----------------------------------------

        find(id: string): Promise<OnboardingTask | null>;
        findAll(options?: PaginationOptions): Promise<OnboardingTask[]>;
        add(input: OnboardingTask): Promise<OnboardingTask>;
        update(input: OnboardingTask): Promise<OnboardingTask>;
        remove(id: string): Promise<boolean>;

        // -----------------------------------------
        // single association(s)
        // -----------------------------------------

        getEmployment(parentId: string): Promise<Employment | null>;
        assignEmployment(parentId: string,childId: string): Promise<Boolean>;
        unassignEmployment(parentId: string,childId: string): Promise<Boolean>;
        getAssigneeCandidate(parentId: string): Promise<Candidate | null>;
        assignAssigneeCandidate(parentId: string,childId: string): Promise<Boolean>;
        unassignAssigneeCandidate(parentId: string,childId: string): Promise<Boolean>;
        getAssigneeRecruiter(parentId: string): Promise<Recruiter | null>;
        assignAssigneeRecruiter(parentId: string,childId: string): Promise<Boolean>;
        unassignAssigneeRecruiter(parentId: string,childId: string): Promise<Boolean>;
        getRelatedOffer(parentId: string): Promise<Offer | null>;
        assignRelatedOffer(parentId: string,childId: string): Promise<Boolean>;
        unassignRelatedOffer(parentId: string,childId: string): Promise<Boolean>;

        // -----------------------------------------
        // multiple association(s)
        // -----------------------------------------
    };
}