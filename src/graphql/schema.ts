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
} from "../backend/types.js";


export const typeDefs = `
type Query {

    health: String!


# -----------------------------------------
# Organization
# -----------------------------------------
    organization(id: ID!): Organization
    organizations: OrganizationQueryResult


# -----------------------------------------
# Department
# -----------------------------------------
    department(id: ID!): Department
    departments: DepartmentQueryResult


# -----------------------------------------
# Recruiter
# -----------------------------------------
    recruiter(id: ID!): Recruiter
    recruiters: RecruiterQueryResult


# -----------------------------------------
# HiringManager
# -----------------------------------------
    hiringManager(id: ID!): HiringManager
    hiringManagers: HiringManagerQueryResult


# -----------------------------------------
# Employee
# -----------------------------------------
    employee(id: ID!): Employee
    employees: EmployeeQueryResult


# -----------------------------------------
# Agency
# -----------------------------------------
    agency(id: ID!): Agency
    agencys: AgencyQueryResult


# -----------------------------------------
# AgencyRecruiter
# -----------------------------------------
    agencyRecruiter(id: ID!): AgencyRecruiter
    agencyRecruiters: AgencyRecruiterQueryResult


# -----------------------------------------
# VendorAgreement
# -----------------------------------------
    vendorAgreement(id: ID!): VendorAgreement
    vendorAgreements: VendorAgreementQueryResult


# -----------------------------------------
# SourcingChannel
# -----------------------------------------
    sourcingChannel(id: ID!): SourcingChannel
    sourcingChannels: SourcingChannelQueryResult


# -----------------------------------------
# JobRequisition
# -----------------------------------------
    jobRequisition(id: ID!): JobRequisition
    jobRequisitions: JobRequisitionQueryResult


# -----------------------------------------
# JobPosting
# -----------------------------------------
    jobPosting(id: ID!): JobPosting
    jobPostings: JobPostingQueryResult


# -----------------------------------------
# Candidate
# -----------------------------------------
    candidate(id: ID!): Candidate
    candidates: CandidateQueryResult


# -----------------------------------------
# Resume
# -----------------------------------------
    resume(id: ID!): Resume
    resumes: ResumeQueryResult


# -----------------------------------------
# WorkExperience
# -----------------------------------------
    workExperience(id: ID!): WorkExperience
    workExperiences: WorkExperienceQueryResult


# -----------------------------------------
# Education
# -----------------------------------------
    education(id: ID!): Education
    educations: EducationQueryResult


# -----------------------------------------
# Certification
# -----------------------------------------
    certification(id: ID!): Certification
    certifications: CertificationQueryResult


# -----------------------------------------
# Skill
# -----------------------------------------
    skill(id: ID!): Skill
    skills: SkillQueryResult


# -----------------------------------------
# Application
# -----------------------------------------
    application(id: ID!): Application
    applications: ApplicationQueryResult


# -----------------------------------------
# ApplicationStageHistory
# -----------------------------------------
    applicationStageHistory(id: ID!): ApplicationStageHistory
    applicationStageHistorys: ApplicationStageHistoryQueryResult


# -----------------------------------------
# Interview
# -----------------------------------------
    interview(id: ID!): Interview
    interviews: InterviewQueryResult


# -----------------------------------------
# InterviewFeedback
# -----------------------------------------
    interviewFeedback(id: ID!): InterviewFeedback
    interviewFeedbacks: InterviewFeedbackQueryResult


# -----------------------------------------
# Assessment
# -----------------------------------------
    assessment(id: ID!): Assessment
    assessments: AssessmentQueryResult


# -----------------------------------------
# Offer
# -----------------------------------------
    offer(id: ID!): Offer
    offers: OfferQueryResult


# -----------------------------------------
# OfferApproval
# -----------------------------------------
    offerApproval(id: ID!): OfferApproval
    offerApprovals: OfferApprovalQueryResult


# -----------------------------------------
# BackgroundCheck
# -----------------------------------------
    backgroundCheck(id: ID!): BackgroundCheck
    backgroundChecks: BackgroundCheckQueryResult


# -----------------------------------------
# Referral
# -----------------------------------------
    referral(id: ID!): Referral
    referrals: ReferralQueryResult


# -----------------------------------------
# Communication
# -----------------------------------------
    communication(id: ID!): Communication
    communications: CommunicationQueryResult


# -----------------------------------------
# Employment
# -----------------------------------------
    employment(id: ID!): Employment
    employments: EmploymentQueryResult


# -----------------------------------------
# OnboardingTask
# -----------------------------------------
    onboardingTask(id: ID!): OnboardingTask
    onboardingTasks: OnboardingTaskQueryResult

}

# -----------------------------------------
# Write Related Functions
# -----------------------------------------
type Mutation {

addOrganization(
        name: String
        legalName: String
        website: String
        headquarters: String
): Organization

updateOrganization(
id: ID!
        name: String
        legalName: String
        website: String
        headquarters: String
): Organization

removeOrganization(id: ID!): Boolean

addDepartment(
        name: String
        code: String
): Department

updateDepartment(
id: ID!
        name: String
        code: String
): Department

removeDepartment(id: ID!): Boolean

addRecruiter(
        firstName: String
        lastName: String
        email: String
        phone: String
        Seniority:  SeniorityLevel
): Recruiter

updateRecruiter(
id: ID!
        firstName: String
        lastName: String
        email: String
        phone: String
        Seniority:  SeniorityLevel
): Recruiter

removeRecruiter(id: ID!): Boolean

addHiringManager(
        firstName: String
        lastName: String
        title: String
        email: String
        phone: String
): HiringManager

updateHiringManager(
id: ID!
        firstName: String
        lastName: String
        title: String
        email: String
        phone: String
): HiringManager

removeHiringManager(id: ID!): Boolean

addEmployee(
        firstName: String
        lastName: String
        title: String
        email: String
): Employee

updateEmployee(
id: ID!
        firstName: String
        lastName: String
        title: String
        email: String
): Employee

removeEmployee(id: ID!): Boolean

addAgency(
        name: String
        website: String
        AgencyType:  AgencyType
): Agency

updateAgency(
id: ID!
        name: String
        website: String
        AgencyType:  AgencyType
): Agency

removeAgency(id: ID!): Boolean

addAgencyRecruiter(
        firstName: String
        lastName: String
        email: String
        phone: String
): AgencyRecruiter

updateAgencyRecruiter(
id: ID!
        firstName: String
        lastName: String
        email: String
        phone: String
): AgencyRecruiter

removeAgencyRecruiter(id: ID!): Boolean

addVendorAgreement(
        agreementNumber: String
        activePeriod: String
        termsUrl: String
): VendorAgreement

updateVendorAgreement(
id: ID!
        agreementNumber: String
        activePeriod: String
        termsUrl: String
): VendorAgreement

removeVendorAgreement(id: ID!): Boolean

addSourcingChannel(
        name: String
        ChannelType:  ChannelType
): SourcingChannel

updateSourcingChannel(
id: ID!
        name: String
        ChannelType:  ChannelType
): SourcingChannel

removeSourcingChannel(id: ID!): Boolean

addJobRequisition(
        requisitionNumber: String
        title: String
        description: String
        headcount: Int
        location: String
        compensation: String
        targetStartDate: String
        EmploymentType:  EmploymentType
        WorkArrangement:  WorkArrangement
        Seniority:  SeniorityLevel
        Status:  RequisitionStatus
): JobRequisition

updateJobRequisition(
id: ID!
        requisitionNumber: String
        title: String
        description: String
        headcount: Int
        location: String
        compensation: String
        targetStartDate: String
        EmploymentType:  EmploymentType
        WorkArrangement:  WorkArrangement
        Seniority:  SeniorityLevel
        Status:  RequisitionStatus
): JobRequisition

removeJobRequisition(id: ID!): Boolean

addJobPosting(
        postingId: String
        title: String
        description: String
        externalUrl: String
        postedDate: String
        closedDate: String
        Status:  PostingStatus
): JobPosting

updateJobPosting(
id: ID!
        postingId: String
        title: String
        description: String
        externalUrl: String
        postedDate: String
        closedDate: String
        Status:  PostingStatus
): JobPosting

removeJobPosting(id: ID!): Boolean

addCandidate(
        firstName: String
        lastName: String
        email: String
        phone: String
        location: String
        linkedin: String
        WorkAuthorization:  WorkAuthorizationStatus
        RelocationPreference:  RelocationPreference
): Candidate

updateCandidate(
id: ID!
        firstName: String
        lastName: String
        email: String
        phone: String
        location: String
        linkedin: String
        WorkAuthorization:  WorkAuthorizationStatus
        RelocationPreference:  RelocationPreference
): Candidate

removeCandidate(id: ID!): Boolean

addResume(
        fileUrl: String
        summary: String
        lastUpdated: String
): Resume

updateResume(
id: ID!
        fileUrl: String
        summary: String
        lastUpdated: String
): Resume

removeResume(id: ID!): Boolean

addWorkExperience(
        companyName: String
        jobTitle: String
        startDate: String
        endDate: String
        description: String
        EmploymentType:  EmploymentType
): WorkExperience

updateWorkExperience(
id: ID!
        companyName: String
        jobTitle: String
        startDate: String
        endDate: String
        description: String
        EmploymentType:  EmploymentType
): WorkExperience

removeWorkExperience(id: ID!): Boolean

addEducation(
        schoolName: String
        fieldOfStudy: String
        graduationDate: String
        Degree:  DegreeType
): Education

updateEducation(
id: ID!
        schoolName: String
        fieldOfStudy: String
        graduationDate: String
        Degree:  DegreeType
): Education

removeEducation(id: ID!): Boolean

addCertification(
        name: String
        issuedBy: String
        issueDate: String
        expirationDate: String
): Certification

updateCertification(
id: ID!
        name: String
        issuedBy: String
        issueDate: String
        expirationDate: String
): Certification

removeCertification(id: ID!): Boolean

addSkill(
        name: String
        Category:  SkillCategory
): Skill

updateSkill(
id: ID!
        name: String
        Category:  SkillCategory
): Skill

removeSkill(id: ID!): Boolean

addApplication(
        applicationNumber: String
        submittedDate: String
        Status:  ApplicationStatus
        Source:  CandidateSource
        CurrentStage:  PipelineStage
): Application

updateApplication(
id: ID!
        applicationNumber: String
        submittedDate: String
        Status:  ApplicationStatus
        Source:  CandidateSource
        CurrentStage:  PipelineStage
): Application

removeApplication(id: ID!): Boolean

addApplicationStageHistory(
        changedAt: String
        notes: String
        Stage:  PipelineStage
): ApplicationStageHistory

updateApplicationStageHistory(
id: ID!
        changedAt: String
        notes: String
        Stage:  PipelineStage
): ApplicationStageHistory

removeApplicationStageHistory(id: ID!): Boolean

addInterview(
        interviewDate: String
        duration: String
        InterviewType:  InterviewType
        Mode:  InterviewMode
        Outcome:  InterviewOutcome
): Interview

updateInterview(
id: ID!
        interviewDate: String
        duration: String
        InterviewType:  InterviewType
        Mode:  InterviewMode
        Outcome:  InterviewOutcome
): Interview

removeInterview(id: ID!): Boolean

addInterviewFeedback(
        rating: Int
        comments: String
        submittedAt: String
        Recommendation:  FeedbackRecommendation
): InterviewFeedback

updateInterviewFeedback(
id: ID!
        rating: Int
        comments: String
        submittedAt: String
        Recommendation:  FeedbackRecommendation
): InterviewFeedback

removeInterviewFeedback(id: ID!): Boolean

addAssessment(
        score: Float
        takenAt: String
        AssessmentType:  AssessmentType
        Status:  AssessmentStatus
): Assessment

updateAssessment(
id: ID!
        score: Float
        takenAt: String
        AssessmentType:  AssessmentType
        Status:  AssessmentStatus
): Assessment

removeAssessment(id: ID!): Boolean

addOffer(
        offerNumber: String
        baseSalary: String
        bonusTarget: String
        equityGrant: String
        startDate: String
        expirationDate: String
        Status:  OfferStatus
        ContractType:  ContractType
): Offer

updateOffer(
id: ID!
        offerNumber: String
        baseSalary: String
        bonusTarget: String
        equityGrant: String
        startDate: String
        expirationDate: String
        Status:  OfferStatus
        ContractType:  ContractType
): Offer

removeOffer(id: ID!): Boolean

addOfferApproval(
        decidedAt: String
        Status:  ApprovalStatus
): OfferApproval

updateOfferApproval(
id: ID!
        decidedAt: String
        Status:  ApprovalStatus
): OfferApproval

removeOfferApproval(id: ID!): Boolean

addBackgroundCheck(
        requestedAt: String
        completedAt: String
        reportUrl: String
        CheckType:  BackgroundCheckType
        Status:  BackgroundCheckStatus
): BackgroundCheck

updateBackgroundCheck(
id: ID!
        requestedAt: String
        completedAt: String
        reportUrl: String
        CheckType:  BackgroundCheckType
        Status:  BackgroundCheckStatus
): BackgroundCheck

removeBackgroundCheck(id: ID!): Boolean

addReferral(
        referralCode: String
        relationship: String
        bonusEligible: Boolean
): Referral

updateReferral(
id: ID!
        referralCode: String
        relationship: String
        bonusEligible: Boolean
): Referral

removeReferral(id: ID!): Boolean

addCommunication(
        subject: String
        message: String
        sentAt: String
        Channel:  CommunicationChannel
        Direction:  CommunicationDirection
): Communication

updateCommunication(
id: ID!
        subject: String
        message: String
        sentAt: String
        Channel:  CommunicationChannel
        Direction:  CommunicationDirection
): Communication

removeCommunication(id: ID!): Boolean

addEmployment(
        employeeNumber: String
        jobTitle: String
        startDate: String
        endDate: String
        EmploymentType:  EmploymentType
): Employment

updateEmployment(
id: ID!
        employeeNumber: String
        jobTitle: String
        startDate: String
        endDate: String
        EmploymentType:  EmploymentType
): Employment

removeEmployment(id: ID!): Boolean

addOnboardingTask(
        taskName: String
        dueDate: String
        completed: Boolean
): OnboardingTask

updateOnboardingTask(
id: ID!
        taskName: String
        dueDate: String
        completed: Boolean
): OnboardingTask

removeOnboardingTask(id: ID!): Boolean
}

# -----------------------------------------
# Organization
# -----------------------------------------
type Organization {
id: ID!
        name: String
        legalName: String
        website: String
        headquarters: String
        departments:  [Department]
        recruiters:  [Recruiter]
        hiringManagers:  [HiringManager]
        sourcingChannels:  [SourcingChannel]
        vendorAgreements:  [VendorAgreement]
        jobRequisitions:  [JobRequisition]

    getDepartments( parentId: ID! ): [Department]!
    addToDepartments( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromDepartments( parentId: ID!, childIds: [ID]! ): Boolean!

    getRecruiters( parentId: ID! ): [Recruiter]!
    addToRecruiters( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromRecruiters( parentId: ID!, childIds: [ID]! ): Boolean!

    getHiringManagers( parentId: ID! ): [HiringManager]!
    addToHiringManagers( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromHiringManagers( parentId: ID!, childIds: [ID]! ): Boolean!

    getSourcingChannels( parentId: ID! ): [SourcingChannel]!
    addToSourcingChannels( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromSourcingChannels( parentId: ID!, childIds: [ID]! ): Boolean!

    getVendorAgreements( parentId: ID! ): [VendorAgreement]!
    addToVendorAgreements( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromVendorAgreements( parentId: ID!, childIds: [ID]! ): Boolean!

    getJobRequisitions( parentId: ID! ): [JobRequisition]!
    addToJobRequisitions( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromJobRequisitions( parentId: ID!, childIds: [ID]! ): Boolean!

}

type OrganizationQueryResult {
cursor: String
hasMore: Boolean!
    organizationPage: [Organization]
}

# -----------------------------------------
# Department
# -----------------------------------------
type Department {
id: ID!
        name: String
        code: String
        organization: Organization
        hiringManagers:  [HiringManager]
        recruiters:  [Recruiter]
        employees:  [Employee]
        jobRequisitions:  [JobRequisition]

    getOrganization( parentId: ID! ): Department
    assignOrganization( parentId: ID!, childId: ID! ): Boolean!
    unassignOrganization( parentId: ID!, childId: ID! ): Boolean!
    getHiringManagers( parentId: ID! ): [HiringManager]!
    addToHiringManagers( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromHiringManagers( parentId: ID!, childIds: [ID]! ): Boolean!

    getRecruiters( parentId: ID! ): [Recruiter]!
    addToRecruiters( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromRecruiters( parentId: ID!, childIds: [ID]! ): Boolean!

    getEmployees( parentId: ID! ): [Employee]!
    addToEmployees( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromEmployees( parentId: ID!, childIds: [ID]! ): Boolean!

    getJobRequisitions( parentId: ID! ): [JobRequisition]!
    addToJobRequisitions( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromJobRequisitions( parentId: ID!, childIds: [ID]! ): Boolean!

}

type DepartmentQueryResult {
cursor: String
hasMore: Boolean!
    departmentPage: [Department]
}

# -----------------------------------------
# Recruiter
# -----------------------------------------
type Recruiter {
id: ID!
        firstName: String
        lastName: String
        email: String
        phone: String
        organization: Organization
        department: Department
        managedRequisitions:  [JobRequisition]
        ownedApplications:  [Application]
        communications:  [Communication]
        seniority:  SeniorityLevel

    getOrganization( parentId: ID! ): Recruiter
    assignOrganization( parentId: ID!, childId: ID! ): Boolean!
    unassignOrganization( parentId: ID!, childId: ID! ): Boolean!
    getDepartment( parentId: ID! ): Recruiter
    assignDepartment( parentId: ID!, childId: ID! ): Boolean!
    unassignDepartment( parentId: ID!, childId: ID! ): Boolean!
    getManagedRequisitions( parentId: ID! ): [JobRequisition]!
    addToManagedRequisitions( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromManagedRequisitions( parentId: ID!, childIds: [ID]! ): Boolean!

    getOwnedApplications( parentId: ID! ): [Application]!
    addToOwnedApplications( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromOwnedApplications( parentId: ID!, childIds: [ID]! ): Boolean!

    getCommunications( parentId: ID! ): [Communication]!
    addToCommunications( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromCommunications( parentId: ID!, childIds: [ID]! ): Boolean!

}

type RecruiterQueryResult {
cursor: String
hasMore: Boolean!
    recruiterPage: [Recruiter]
}

# -----------------------------------------
# HiringManager
# -----------------------------------------
type HiringManager {
id: ID!
        firstName: String
        lastName: String
        title: String
        email: String
        phone: String
        organization: Organization
        department: Department
        jobRequisitions:  [JobRequisition]

    getOrganization( parentId: ID! ): HiringManager
    assignOrganization( parentId: ID!, childId: ID! ): Boolean!
    unassignOrganization( parentId: ID!, childId: ID! ): Boolean!
    getDepartment( parentId: ID! ): HiringManager
    assignDepartment( parentId: ID!, childId: ID! ): Boolean!
    unassignDepartment( parentId: ID!, childId: ID! ): Boolean!
    getJobRequisitions( parentId: ID! ): [JobRequisition]!
    addToJobRequisitions( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromJobRequisitions( parentId: ID!, childIds: [ID]! ): Boolean!

}

type HiringManagerQueryResult {
cursor: String
hasMore: Boolean!
    hiringManagerPage: [HiringManager]
}

# -----------------------------------------
# Employee
# -----------------------------------------
type Employee {
id: ID!
        firstName: String
        lastName: String
        title: String
        email: String
        organization: Organization
        department: Department
        interviewFeedbacks:  [InterviewFeedback]
        referralsMade:  [Referral]
        offerApprovals:  [OfferApproval]

    getOrganization( parentId: ID! ): Employee
    assignOrganization( parentId: ID!, childId: ID! ): Boolean!
    unassignOrganization( parentId: ID!, childId: ID! ): Boolean!
    getDepartment( parentId: ID! ): Employee
    assignDepartment( parentId: ID!, childId: ID! ): Boolean!
    unassignDepartment( parentId: ID!, childId: ID! ): Boolean!
    getInterviewFeedbacks( parentId: ID! ): [InterviewFeedback]!
    addToInterviewFeedbacks( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromInterviewFeedbacks( parentId: ID!, childIds: [ID]! ): Boolean!

    getReferralsMade( parentId: ID! ): [Referral]!
    addToReferralsMade( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromReferralsMade( parentId: ID!, childIds: [ID]! ): Boolean!

    getOfferApprovals( parentId: ID! ): [OfferApproval]!
    addToOfferApprovals( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromOfferApprovals( parentId: ID!, childIds: [ID]! ): Boolean!

}

type EmployeeQueryResult {
cursor: String
hasMore: Boolean!
    employeePage: [Employee]
}

# -----------------------------------------
# Agency
# -----------------------------------------
type Agency {
id: ID!
        name: String
        website: String
        recruiters:  [AgencyRecruiter]
        vendorAgreements:  [VendorAgreement]
        backgroundChecks:  [BackgroundCheck]
        agencyType:  AgencyType

    getRecruiters( parentId: ID! ): [AgencyRecruiter]!
    addToRecruiters( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromRecruiters( parentId: ID!, childIds: [ID]! ): Boolean!

    getVendorAgreements( parentId: ID! ): [VendorAgreement]!
    addToVendorAgreements( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromVendorAgreements( parentId: ID!, childIds: [ID]! ): Boolean!

    getBackgroundChecks( parentId: ID! ): [BackgroundCheck]!
    addToBackgroundChecks( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromBackgroundChecks( parentId: ID!, childIds: [ID]! ): Boolean!

}

type AgencyQueryResult {
cursor: String
hasMore: Boolean!
    agencyPage: [Agency]
}

# -----------------------------------------
# AgencyRecruiter
# -----------------------------------------
type AgencyRecruiter {
id: ID!
        firstName: String
        lastName: String
        email: String
        phone: String
        agency: Agency
        submittedApplications:  [Application]
        referrals:  [Referral]

    getAgency( parentId: ID! ): AgencyRecruiter
    assignAgency( parentId: ID!, childId: ID! ): Boolean!
    unassignAgency( parentId: ID!, childId: ID! ): Boolean!
    getSubmittedApplications( parentId: ID! ): [Application]!
    addToSubmittedApplications( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromSubmittedApplications( parentId: ID!, childIds: [ID]! ): Boolean!

    getReferrals( parentId: ID! ): [Referral]!
    addToReferrals( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromReferrals( parentId: ID!, childIds: [ID]! ): Boolean!

}

type AgencyRecruiterQueryResult {
cursor: String
hasMore: Boolean!
    agencyRecruiterPage: [AgencyRecruiter]
}

# -----------------------------------------
# VendorAgreement
# -----------------------------------------
type VendorAgreement {
id: ID!
        agreementNumber: String
        activePeriod: String
        termsUrl: String
        organization: Organization
        agency: Agency

    getOrganization( parentId: ID! ): VendorAgreement
    assignOrganization( parentId: ID!, childId: ID! ): Boolean!
    unassignOrganization( parentId: ID!, childId: ID! ): Boolean!
    getAgency( parentId: ID! ): VendorAgreement
    assignAgency( parentId: ID!, childId: ID! ): Boolean!
    unassignAgency( parentId: ID!, childId: ID! ): Boolean!
}

type VendorAgreementQueryResult {
cursor: String
hasMore: Boolean!
    vendorAgreementPage: [VendorAgreement]
}

# -----------------------------------------
# SourcingChannel
# -----------------------------------------
type SourcingChannel {
id: ID!
        name: String
        organization: Organization
        jobPostings:  [JobPosting]
        channelType:  ChannelType

    getOrganization( parentId: ID! ): SourcingChannel
    assignOrganization( parentId: ID!, childId: ID! ): Boolean!
    unassignOrganization( parentId: ID!, childId: ID! ): Boolean!
    getJobPostings( parentId: ID! ): [JobPosting]!
    addToJobPostings( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromJobPostings( parentId: ID!, childIds: [ID]! ): Boolean!

}

type SourcingChannelQueryResult {
cursor: String
hasMore: Boolean!
    sourcingChannelPage: [SourcingChannel]
}

# -----------------------------------------
# JobRequisition
# -----------------------------------------
type JobRequisition {
id: ID!
        requisitionNumber: String
        title: String
        description: String
        headcount: Int
        location: String
        compensation: String
        targetStartDate: String
        organization: Organization
        department: Department
        hiringManager: HiringManager
        recruiter: Recruiter
        jobPostings:  [JobPosting]
        applications:  [Application]
        employmentType:  EmploymentType
        workArrangement:  WorkArrangement
        seniority:  SeniorityLevel
        status:  RequisitionStatus

    getOrganization( parentId: ID! ): JobRequisition
    assignOrganization( parentId: ID!, childId: ID! ): Boolean!
    unassignOrganization( parentId: ID!, childId: ID! ): Boolean!
    getDepartment( parentId: ID! ): JobRequisition
    assignDepartment( parentId: ID!, childId: ID! ): Boolean!
    unassignDepartment( parentId: ID!, childId: ID! ): Boolean!
    getHiringManager( parentId: ID! ): JobRequisition
    assignHiringManager( parentId: ID!, childId: ID! ): Boolean!
    unassignHiringManager( parentId: ID!, childId: ID! ): Boolean!
    getRecruiter( parentId: ID! ): JobRequisition
    assignRecruiter( parentId: ID!, childId: ID! ): Boolean!
    unassignRecruiter( parentId: ID!, childId: ID! ): Boolean!
    getJobPostings( parentId: ID! ): [JobPosting]!
    addToJobPostings( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromJobPostings( parentId: ID!, childIds: [ID]! ): Boolean!

    getApplications( parentId: ID! ): [Application]!
    addToApplications( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromApplications( parentId: ID!, childIds: [ID]! ): Boolean!

}

type JobRequisitionQueryResult {
cursor: String
hasMore: Boolean!
    jobRequisitionPage: [JobRequisition]
}

# -----------------------------------------
# JobPosting
# -----------------------------------------
type JobPosting {
id: ID!
        postingId: String
        title: String
        description: String
        externalUrl: String
        postedDate: String
        closedDate: String
        requisition: JobRequisition
        channels:  [SourcingChannel]
        applications:  [Application]
        status:  PostingStatus

    getRequisition( parentId: ID! ): JobPosting
    assignRequisition( parentId: ID!, childId: ID! ): Boolean!
    unassignRequisition( parentId: ID!, childId: ID! ): Boolean!
    getChannels( parentId: ID! ): [SourcingChannel]!
    addToChannels( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromChannels( parentId: ID!, childIds: [ID]! ): Boolean!

    getApplications( parentId: ID! ): [Application]!
    addToApplications( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromApplications( parentId: ID!, childIds: [ID]! ): Boolean!

}

type JobPostingQueryResult {
cursor: String
hasMore: Boolean!
    jobPostingPage: [JobPosting]
}

# -----------------------------------------
# Candidate
# -----------------------------------------
type Candidate {
id: ID!
        firstName: String
        lastName: String
        email: String
        phone: String
        location: String
        linkedin: String
        applications:  [Application]
        resumes:  [Resume]
        referrals:  [Referral]
        communications:  [Communication]
        workAuthorization:  WorkAuthorizationStatus
        relocationPreference:  RelocationPreference

    getApplications( parentId: ID! ): [Application]!
    addToApplications( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromApplications( parentId: ID!, childIds: [ID]! ): Boolean!

    getResumes( parentId: ID! ): [Resume]!
    addToResumes( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromResumes( parentId: ID!, childIds: [ID]! ): Boolean!

    getReferrals( parentId: ID! ): [Referral]!
    addToReferrals( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromReferrals( parentId: ID!, childIds: [ID]! ): Boolean!

    getCommunications( parentId: ID! ): [Communication]!
    addToCommunications( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromCommunications( parentId: ID!, childIds: [ID]! ): Boolean!

}

type CandidateQueryResult {
cursor: String
hasMore: Boolean!
    candidatePage: [Candidate]
}

# -----------------------------------------
# Resume
# -----------------------------------------
type Resume {
id: ID!
        fileUrl: String
        summary: String
        lastUpdated: String
        candidate: Candidate
        experiences:  [WorkExperience]
        educations:  [Education]
        certifications:  [Certification]
        skills:  [Skill]

    getCandidate( parentId: ID! ): Resume
    assignCandidate( parentId: ID!, childId: ID! ): Boolean!
    unassignCandidate( parentId: ID!, childId: ID! ): Boolean!
    getExperiences( parentId: ID! ): [WorkExperience]!
    addToExperiences( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromExperiences( parentId: ID!, childIds: [ID]! ): Boolean!

    getEducations( parentId: ID! ): [Education]!
    addToEducations( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromEducations( parentId: ID!, childIds: [ID]! ): Boolean!

    getCertifications( parentId: ID! ): [Certification]!
    addToCertifications( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromCertifications( parentId: ID!, childIds: [ID]! ): Boolean!

    getSkills( parentId: ID! ): [Skill]!
    addToSkills( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromSkills( parentId: ID!, childIds: [ID]! ): Boolean!

}

type ResumeQueryResult {
cursor: String
hasMore: Boolean!
    resumePage: [Resume]
}

# -----------------------------------------
# WorkExperience
# -----------------------------------------
type WorkExperience {
id: ID!
        companyName: String
        jobTitle: String
        startDate: String
        endDate: String
        description: String
        resume: Resume
        employmentType:  EmploymentType

    getResume( parentId: ID! ): WorkExperience
    assignResume( parentId: ID!, childId: ID! ): Boolean!
    unassignResume( parentId: ID!, childId: ID! ): Boolean!
}

type WorkExperienceQueryResult {
cursor: String
hasMore: Boolean!
    workExperiencePage: [WorkExperience]
}

# -----------------------------------------
# Education
# -----------------------------------------
type Education {
id: ID!
        schoolName: String
        fieldOfStudy: String
        graduationDate: String
        resume: Resume
        degree:  DegreeType

    getResume( parentId: ID! ): Education
    assignResume( parentId: ID!, childId: ID! ): Boolean!
    unassignResume( parentId: ID!, childId: ID! ): Boolean!
}

type EducationQueryResult {
cursor: String
hasMore: Boolean!
    educationPage: [Education]
}

# -----------------------------------------
# Certification
# -----------------------------------------
type Certification {
id: ID!
        name: String
        issuedBy: String
        issueDate: String
        expirationDate: String
        resume: Resume

    getResume( parentId: ID! ): Certification
    assignResume( parentId: ID!, childId: ID! ): Boolean!
    unassignResume( parentId: ID!, childId: ID! ): Boolean!
}

type CertificationQueryResult {
cursor: String
hasMore: Boolean!
    certificationPage: [Certification]
}

# -----------------------------------------
# Skill
# -----------------------------------------
type Skill {
id: ID!
        name: String
        resumes:  [Resume]
        category:  SkillCategory

    getResumes( parentId: ID! ): [Resume]!
    addToResumes( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromResumes( parentId: ID!, childIds: [ID]! ): Boolean!

}

type SkillQueryResult {
cursor: String
hasMore: Boolean!
    skillPage: [Skill]
}

# -----------------------------------------
# Application
# -----------------------------------------
type Application {
id: ID!
        applicationNumber: String
        submittedDate: String
        candidate: Candidate
        requisition: JobRequisition
        jobPosting: JobPosting
        recruiter: Recruiter
        agencyRecruiter: AgencyRecruiter
        resume: Resume
        interviews:  [Interview]
        assessments:  [Assessment]
        offer: Offer
        backgroundChecks:  [BackgroundCheck]
        stageHistory:  [ApplicationStageHistory]
        communications:  [Communication]
        status:  ApplicationStatus
        source:  CandidateSource
        currentStage:  PipelineStage

    getCandidate( parentId: ID! ): Application
    assignCandidate( parentId: ID!, childId: ID! ): Boolean!
    unassignCandidate( parentId: ID!, childId: ID! ): Boolean!
    getRequisition( parentId: ID! ): Application
    assignRequisition( parentId: ID!, childId: ID! ): Boolean!
    unassignRequisition( parentId: ID!, childId: ID! ): Boolean!
    getJobPosting( parentId: ID! ): Application
    assignJobPosting( parentId: ID!, childId: ID! ): Boolean!
    unassignJobPosting( parentId: ID!, childId: ID! ): Boolean!
    getRecruiter( parentId: ID! ): Application
    assignRecruiter( parentId: ID!, childId: ID! ): Boolean!
    unassignRecruiter( parentId: ID!, childId: ID! ): Boolean!
    getAgencyRecruiter( parentId: ID! ): Application
    assignAgencyRecruiter( parentId: ID!, childId: ID! ): Boolean!
    unassignAgencyRecruiter( parentId: ID!, childId: ID! ): Boolean!
    getResume( parentId: ID! ): Application
    assignResume( parentId: ID!, childId: ID! ): Boolean!
    unassignResume( parentId: ID!, childId: ID! ): Boolean!
    getOffer( parentId: ID! ): Application
    assignOffer( parentId: ID!, childId: ID! ): Boolean!
    unassignOffer( parentId: ID!, childId: ID! ): Boolean!
    getInterviews( parentId: ID! ): [Interview]!
    addToInterviews( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromInterviews( parentId: ID!, childIds: [ID]! ): Boolean!

    getAssessments( parentId: ID! ): [Assessment]!
    addToAssessments( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromAssessments( parentId: ID!, childIds: [ID]! ): Boolean!

    getBackgroundChecks( parentId: ID! ): [BackgroundCheck]!
    addToBackgroundChecks( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromBackgroundChecks( parentId: ID!, childIds: [ID]! ): Boolean!

    getStageHistory( parentId: ID! ): [ApplicationStageHistory]!
    addToStageHistory( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromStageHistory( parentId: ID!, childIds: [ID]! ): Boolean!

    getCommunications( parentId: ID! ): [Communication]!
    addToCommunications( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromCommunications( parentId: ID!, childIds: [ID]! ): Boolean!

}

type ApplicationQueryResult {
cursor: String
hasMore: Boolean!
    applicationPage: [Application]
}

# -----------------------------------------
# ApplicationStageHistory
# -----------------------------------------
type ApplicationStageHistory {
id: ID!
        changedAt: String
        notes: String
        application: Application
        stage:  PipelineStage

    getApplication( parentId: ID! ): ApplicationStageHistory
    assignApplication( parentId: ID!, childId: ID! ): Boolean!
    unassignApplication( parentId: ID!, childId: ID! ): Boolean!
}

type ApplicationStageHistoryQueryResult {
cursor: String
hasMore: Boolean!
    applicationStageHistoryPage: [ApplicationStageHistory]
}

# -----------------------------------------
# Interview
# -----------------------------------------
type Interview {
id: ID!
        interviewDate: String
        duration: String
        application: Application
        interviewers:  [Employee]
        feedback:  [InterviewFeedback]
        interviewType:  InterviewType
        mode:  InterviewMode
        outcome:  InterviewOutcome

    getApplication( parentId: ID! ): Interview
    assignApplication( parentId: ID!, childId: ID! ): Boolean!
    unassignApplication( parentId: ID!, childId: ID! ): Boolean!
    getInterviewers( parentId: ID! ): [Employee]!
    addToInterviewers( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromInterviewers( parentId: ID!, childIds: [ID]! ): Boolean!

    getFeedback( parentId: ID! ): [InterviewFeedback]!
    addToFeedback( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromFeedback( parentId: ID!, childIds: [ID]! ): Boolean!

}

type InterviewQueryResult {
cursor: String
hasMore: Boolean!
    interviewPage: [Interview]
}

# -----------------------------------------
# InterviewFeedback
# -----------------------------------------
type InterviewFeedback {
id: ID!
        rating: Int
        comments: String
        submittedAt: String
        interview: Interview
        interviewer: Employee
        recommendation:  FeedbackRecommendation

    getInterview( parentId: ID! ): InterviewFeedback
    assignInterview( parentId: ID!, childId: ID! ): Boolean!
    unassignInterview( parentId: ID!, childId: ID! ): Boolean!
    getInterviewer( parentId: ID! ): InterviewFeedback
    assignInterviewer( parentId: ID!, childId: ID! ): Boolean!
    unassignInterviewer( parentId: ID!, childId: ID! ): Boolean!
}

type InterviewFeedbackQueryResult {
cursor: String
hasMore: Boolean!
    interviewFeedbackPage: [InterviewFeedback]
}

# -----------------------------------------
# Assessment
# -----------------------------------------
type Assessment {
id: ID!
        score: Float
        takenAt: String
        application: Application
        assessmentType:  AssessmentType
        status:  AssessmentStatus

    getApplication( parentId: ID! ): Assessment
    assignApplication( parentId: ID!, childId: ID! ): Boolean!
    unassignApplication( parentId: ID!, childId: ID! ): Boolean!
}

type AssessmentQueryResult {
cursor: String
hasMore: Boolean!
    assessmentPage: [Assessment]
}

# -----------------------------------------
# Offer
# -----------------------------------------
type Offer {
id: ID!
        offerNumber: String
        baseSalary: String
        bonusTarget: String
        equityGrant: String
        startDate: String
        expirationDate: String
        application: Application
        approvals:  [OfferApproval]
        status:  OfferStatus
        contractType:  ContractType

    getApplication( parentId: ID! ): Offer
    assignApplication( parentId: ID!, childId: ID! ): Boolean!
    unassignApplication( parentId: ID!, childId: ID! ): Boolean!
    getApprovals( parentId: ID! ): [OfferApproval]!
    addToApprovals( parentId: ID!, childIds: [ID]! ): Boolean!
    removeFromApprovals( parentId: ID!, childIds: [ID]! ): Boolean!

}

type OfferQueryResult {
cursor: String
hasMore: Boolean!
    offerPage: [Offer]
}

# -----------------------------------------
# OfferApproval
# -----------------------------------------
type OfferApproval {
id: ID!
        decidedAt: String
        offer: Offer
        approver: Employee
        status:  ApprovalStatus

    getOffer( parentId: ID! ): OfferApproval
    assignOffer( parentId: ID!, childId: ID! ): Boolean!
    unassignOffer( parentId: ID!, childId: ID! ): Boolean!
    getApprover( parentId: ID! ): OfferApproval
    assignApprover( parentId: ID!, childId: ID! ): Boolean!
    unassignApprover( parentId: ID!, childId: ID! ): Boolean!
}

type OfferApprovalQueryResult {
cursor: String
hasMore: Boolean!
    offerApprovalPage: [OfferApproval]
}

# -----------------------------------------
# BackgroundCheck
# -----------------------------------------
type BackgroundCheck {
id: ID!
        requestedAt: String
        completedAt: String
        reportUrl: String
        application: Application
        agency: Agency
        checkType:  BackgroundCheckType
        status:  BackgroundCheckStatus

    getApplication( parentId: ID! ): BackgroundCheck
    assignApplication( parentId: ID!, childId: ID! ): Boolean!
    unassignApplication( parentId: ID!, childId: ID! ): Boolean!
    getAgency( parentId: ID! ): BackgroundCheck
    assignAgency( parentId: ID!, childId: ID! ): Boolean!
    unassignAgency( parentId: ID!, childId: ID! ): Boolean!
}

type BackgroundCheckQueryResult {
cursor: String
hasMore: Boolean!
    backgroundCheckPage: [BackgroundCheck]
}

# -----------------------------------------
# Referral
# -----------------------------------------
type Referral {
id: ID!
        referralCode: String
        relationship: String
        bonusEligible: Boolean
        candidate: Candidate
        referrerEmployee: Employee
        referrerAgencyRecruiter: AgencyRecruiter

    getCandidate( parentId: ID! ): Referral
    assignCandidate( parentId: ID!, childId: ID! ): Boolean!
    unassignCandidate( parentId: ID!, childId: ID! ): Boolean!
    getReferrerEmployee( parentId: ID! ): Referral
    assignReferrerEmployee( parentId: ID!, childId: ID! ): Boolean!
    unassignReferrerEmployee( parentId: ID!, childId: ID! ): Boolean!
    getReferrerAgencyRecruiter( parentId: ID! ): Referral
    assignReferrerAgencyRecruiter( parentId: ID!, childId: ID! ): Boolean!
    unassignReferrerAgencyRecruiter( parentId: ID!, childId: ID! ): Boolean!
}

type ReferralQueryResult {
cursor: String
hasMore: Boolean!
    referralPage: [Referral]
}

# -----------------------------------------
# Communication
# -----------------------------------------
type Communication {
id: ID!
        subject: String
        message: String
        sentAt: String
        application: Application
        senderRecruiter: Recruiter
        recipientCandidate: Candidate
        channel:  CommunicationChannel
        direction:  CommunicationDirection

    getApplication( parentId: ID! ): Communication
    assignApplication( parentId: ID!, childId: ID! ): Boolean!
    unassignApplication( parentId: ID!, childId: ID! ): Boolean!
    getSenderRecruiter( parentId: ID! ): Communication
    assignSenderRecruiter( parentId: ID!, childId: ID! ): Boolean!
    unassignSenderRecruiter( parentId: ID!, childId: ID! ): Boolean!
    getRecipientCandidate( parentId: ID! ): Communication
    assignRecipientCandidate( parentId: ID!, childId: ID! ): Boolean!
    unassignRecipientCandidate( parentId: ID!, childId: ID! ): Boolean!
}

type CommunicationQueryResult {
cursor: String
hasMore: Boolean!
    communicationPage: [Communication]
}

# -----------------------------------------
# Employment
# -----------------------------------------
type Employment {
id: ID!
        employeeNumber: String
        jobTitle: String
        startDate: String
        endDate: String
        offer: Offer
        candidate: Candidate
        organization: Organization
        department: Department
        employmentType:  EmploymentType

    getOffer( parentId: ID! ): Employment
    assignOffer( parentId: ID!, childId: ID! ): Boolean!
    unassignOffer( parentId: ID!, childId: ID! ): Boolean!
    getCandidate( parentId: ID! ): Employment
    assignCandidate( parentId: ID!, childId: ID! ): Boolean!
    unassignCandidate( parentId: ID!, childId: ID! ): Boolean!
    getOrganization( parentId: ID! ): Employment
    assignOrganization( parentId: ID!, childId: ID! ): Boolean!
    unassignOrganization( parentId: ID!, childId: ID! ): Boolean!
    getDepartment( parentId: ID! ): Employment
    assignDepartment( parentId: ID!, childId: ID! ): Boolean!
    unassignDepartment( parentId: ID!, childId: ID! ): Boolean!
}

type EmploymentQueryResult {
cursor: String
hasMore: Boolean!
    employmentPage: [Employment]
}

# -----------------------------------------
# OnboardingTask
# -----------------------------------------
type OnboardingTask {
id: ID!
        taskName: String
        dueDate: String
        completed: Boolean
        employment: Employment
        assigneeCandidate: Candidate
        assigneeRecruiter: Recruiter
        relatedOffer: Offer

    getEmployment( parentId: ID! ): OnboardingTask
    assignEmployment( parentId: ID!, childId: ID! ): Boolean!
    unassignEmployment( parentId: ID!, childId: ID! ): Boolean!
    getAssigneeCandidate( parentId: ID! ): OnboardingTask
    assignAssigneeCandidate( parentId: ID!, childId: ID! ): Boolean!
    unassignAssigneeCandidate( parentId: ID!, childId: ID! ): Boolean!
    getAssigneeRecruiter( parentId: ID! ): OnboardingTask
    assignAssigneeRecruiter( parentId: ID!, childId: ID! ): Boolean!
    unassignAssigneeRecruiter( parentId: ID!, childId: ID! ): Boolean!
    getRelatedOffer( parentId: ID! ): OnboardingTask
    assignRelatedOffer( parentId: ID!, childId: ID! ): Boolean!
    unassignRelatedOffer( parentId: ID!, childId: ID! ): Boolean!
}

type OnboardingTaskQueryResult {
cursor: String
hasMore: Boolean!
    onboardingTaskPage: [OnboardingTask]
}



# -----------------------------------------
# EmploymentType
# -----------------------------------------
enum EmploymentType {
        FullTime
        PartTime
        Contract
        Internship
        Temporary
}
# -----------------------------------------
# WorkArrangement
# -----------------------------------------
enum WorkArrangement {
        Onsite
        Remote
        Hybrid
}
# -----------------------------------------
# SeniorityLevel
# -----------------------------------------
enum SeniorityLevel {
        Junior
        Mid
        Senior
        Lead
        Manager
        Director
        Executive
}
# -----------------------------------------
# RequisitionStatus
# -----------------------------------------
enum RequisitionStatus {
        Draft
        Open
        OnHold
        Closed
        Cancelled
}
# -----------------------------------------
# PostingStatus
# -----------------------------------------
enum PostingStatus {
        Draft
        Published
        Closed
        Archived
}
# -----------------------------------------
# ApplicationStatus
# -----------------------------------------
enum ApplicationStatus {
        New
        Screening
        Interviewing
        OfferExtended
        Hired
        Rejected
        Withdrawn
}
# -----------------------------------------
# CandidateSource
# -----------------------------------------
enum CandidateSource {
        JobBoard
        CareerSite
        Referral
        Agency
        Social
        Event
        Sourcing
        Internal
}
# -----------------------------------------
# InterviewType
# -----------------------------------------
enum InterviewType {
        PhoneScreen
        Technical
        Behavioral
        Panel
        HiringManager
        Executive
}
# -----------------------------------------
# InterviewMode
# -----------------------------------------
enum InterviewMode {
        Phone
        Video
        Onsite
}
# -----------------------------------------
# InterviewOutcome
# -----------------------------------------
enum InterviewOutcome {
        Pending
        Pass
        Fail
        NoShow
}
# -----------------------------------------
# FeedbackRecommendation
# -----------------------------------------
enum FeedbackRecommendation {
        StrongHire
        Hire
        Mixed
        NoHire
        StrongNoHire
}
# -----------------------------------------
# AssessmentType
# -----------------------------------------
enum AssessmentType {
        CodingTest
        CaseStudy
        Personality
        Aptitude
        Language
}
# -----------------------------------------
# AssessmentStatus
# -----------------------------------------
enum AssessmentStatus {
        Assigned
        InProgress
        Completed
        Expired
}
# -----------------------------------------
# OfferStatus
# -----------------------------------------
enum OfferStatus {
        Draft
        Sent
        Accepted
        Declined
        Expired
        Withdrawn
}
# -----------------------------------------
# ApprovalStatus
# -----------------------------------------
enum ApprovalStatus {
        Pending
        Approved
        Rejected
}
# -----------------------------------------
# BackgroundCheckType
# -----------------------------------------
enum BackgroundCheckType {
        Criminal
        EmploymentVerification
        EducationVerification
        Credit
        DrugScreen
}
# -----------------------------------------
# BackgroundCheckStatus
# -----------------------------------------
enum BackgroundCheckStatus {
        Requested
        InProgress
        Clear
        Consider
        AdverseAction
        Failed
}
# -----------------------------------------
# ChannelType
# -----------------------------------------
enum ChannelType {
        JobBoard
        SocialNetwork
        Agency
        University
        Event
        InternalPortal
}
# -----------------------------------------
# WorkAuthorizationStatus
# -----------------------------------------
enum WorkAuthorizationStatus {
        Authorized
        RequiresSponsorship
        NotAuthorized
        Limited
}
# -----------------------------------------
# DegreeType
# -----------------------------------------
enum DegreeType {
        HighSchool
        Associate
        Bachelor
        Master
        Doctorate
        Bootcamp
        Certificate
}
# -----------------------------------------
# SkillCategory
# -----------------------------------------
enum SkillCategory {
        Programming
        Data
        Design
        Product
        Marketing
        Sales
        Operations
        Finance
        HR
        Legal
}
# -----------------------------------------
# ContractType
# -----------------------------------------
enum ContractType {
        Permanent
        FixedTerm
        Contractor
}
# -----------------------------------------
# CommunicationChannel
# -----------------------------------------
enum CommunicationChannel {
        Email
        Phone
        SMS
        InApp
        Video
}
# -----------------------------------------
# CommunicationDirection
# -----------------------------------------
enum CommunicationDirection {
        Inbound
        Outbound
}
# -----------------------------------------
# RelocationPreference
# -----------------------------------------
enum RelocationPreference {
        TRUE
        FALSE
        Negotiable
}
# -----------------------------------------
# AgencyType
# -----------------------------------------
enum AgencyType {
        Contingency
        Retained
        RPO
}
# -----------------------------------------
# PipelineStage
# -----------------------------------------
enum PipelineStage {
        Sourcing
        Applied
        Screening
        Interview
        Decision
        Offer
        Hired
        Rejected
}



# -----------------------------------------
# Money
# -----------------------------------------
type Money {
        amount: Float
        currency: String
}
# -----------------------------------------
# Address
# -----------------------------------------
type Address {
        street: String
        city: String
        state: String
        postalCode: String
        country: String
}
# -----------------------------------------
# EmailAddress
# -----------------------------------------
type EmailAddress {
        value: String
}
# -----------------------------------------
# PhoneNumber
# -----------------------------------------
type PhoneNumber {
        countryCode: String
        number: String
}
# -----------------------------------------
# URL
# -----------------------------------------
type URL {
        value: String
}
# -----------------------------------------
# Percentage
# -----------------------------------------
type Percentage {
        value: Float
}
# -----------------------------------------
# Duration
# -----------------------------------------
type Duration {
        minutes: Int
}
# -----------------------------------------
# CompensationRange
# -----------------------------------------
type CompensationRange {
        minAmount: Float
        maxAmount: Float
        currency: String
}
# -----------------------------------------
# DateRange
# -----------------------------------------
type DateRange {
        startDate: String
        endDate: String
}
`;

