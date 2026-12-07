import {
    BackendAPI,
    PaginationOptions
} from "../backend/api.js";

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

interface ResolverContext {
backend: BackendAPI;
}

interface ParentIdentifier {
    parentId: string;
}

interface ParentChildIdentifiers {
    parentId: string;
    childId: string;
}

interface ParentChildrenIdentifiers {
    parentId: string;
    childIds: string[];
}

type ResolverParent = unknown;

export const resolvers = {

Query: {

    health: () => "OK",

    //////////////////////////
    // Organization
    //////////////////////////
    organization: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.find( id );
    },

    organizations: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.findAll({ pageSize, after });
    },
    //////////////////////////
    // Department
    //////////////////////////
    department: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.department.find( id );
    },

    departments: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.findAll({ pageSize, after });
    },
    //////////////////////////
    // Recruiter
    //////////////////////////
    recruiter: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.find( id );
    },

    recruiters: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.findAll({ pageSize, after });
    },
    //////////////////////////
    // HiringManager
    //////////////////////////
    hiringManager: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.hiringManager.find( id );
    },

    hiringManagers: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.hiringManager.findAll({ pageSize, after });
    },
    //////////////////////////
    // Employee
    //////////////////////////
    employee: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.find( id );
    },

    employees: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.findAll({ pageSize, after });
    },
    //////////////////////////
    // Agency
    //////////////////////////
    agency: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.find( id );
    },

    agencys: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.findAll({ pageSize, after });
    },
    //////////////////////////
    // AgencyRecruiter
    //////////////////////////
    agencyRecruiter: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.agencyRecruiter.find( id );
    },

    agencyRecruiters: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.agencyRecruiter.findAll({ pageSize, after });
    },
    //////////////////////////
    // VendorAgreement
    //////////////////////////
    vendorAgreement: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.vendorAgreement.find( id );
    },

    vendorAgreements: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.vendorAgreement.findAll({ pageSize, after });
    },
    //////////////////////////
    // SourcingChannel
    //////////////////////////
    sourcingChannel: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.sourcingChannel.find( id );
    },

    sourcingChannels: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.sourcingChannel.findAll({ pageSize, after });
    },
    //////////////////////////
    // JobRequisition
    //////////////////////////
    jobRequisition: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.find( id );
    },

    jobRequisitions: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.findAll({ pageSize, after });
    },
    //////////////////////////
    // JobPosting
    //////////////////////////
    jobPosting: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.jobPosting.find( id );
    },

    jobPostings: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobPosting.findAll({ pageSize, after });
    },
    //////////////////////////
    // Candidate
    //////////////////////////
    candidate: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.find( id );
    },

    candidates: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.findAll({ pageSize, after });
    },
    //////////////////////////
    // Resume
    //////////////////////////
    resume: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.find( id );
    },

    resumes: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.findAll({ pageSize, after });
    },
    //////////////////////////
    // WorkExperience
    //////////////////////////
    workExperience: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.workExperience.find( id );
    },

    workExperiences: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.workExperience.findAll({ pageSize, after });
    },
    //////////////////////////
    // Education
    //////////////////////////
    education: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.education.find( id );
    },

    educations: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.education.findAll({ pageSize, after });
    },
    //////////////////////////
    // Certification
    //////////////////////////
    certification: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.certification.find( id );
    },

    certifications: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.certification.findAll({ pageSize, after });
    },
    //////////////////////////
    // Skill
    //////////////////////////
    skill: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.skill.find( id );
    },

    skills: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.skill.findAll({ pageSize, after });
    },
    //////////////////////////
    // Application
    //////////////////////////
    application: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.application.find( id );
    },

    applications: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.findAll({ pageSize, after });
    },
    //////////////////////////
    // ApplicationStageHistory
    //////////////////////////
    applicationStageHistory: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.applicationStageHistory.find( id );
    },

    applicationStageHistorys: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.applicationStageHistory.findAll({ pageSize, after });
    },
    //////////////////////////
    // Interview
    //////////////////////////
    interview: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.interview.find( id );
    },

    interviews: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.interview.findAll({ pageSize, after });
    },
    //////////////////////////
    // InterviewFeedback
    //////////////////////////
    interviewFeedback: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.interviewFeedback.find( id );
    },

    interviewFeedbacks: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.interviewFeedback.findAll({ pageSize, after });
    },
    //////////////////////////
    // Assessment
    //////////////////////////
    assessment: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.assessment.find( id );
    },

    assessments: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.assessment.findAll({ pageSize, after });
    },
    //////////////////////////
    // Offer
    //////////////////////////
    offer: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.offer.find( id );
    },

    offers: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.offer.findAll({ pageSize, after });
    },
    //////////////////////////
    // OfferApproval
    //////////////////////////
    offerApproval: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.offerApproval.find( id );
    },

    offerApprovals: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.offerApproval.findAll({ pageSize, after });
    },
    //////////////////////////
    // BackgroundCheck
    //////////////////////////
    backgroundCheck: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.backgroundCheck.find( id );
    },

    backgroundChecks: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.backgroundCheck.findAll({ pageSize, after });
    },
    //////////////////////////
    // Referral
    //////////////////////////
    referral: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.referral.find( id );
    },

    referrals: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.referral.findAll({ pageSize, after });
    },
    //////////////////////////
    // Communication
    //////////////////////////
    communication: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.communication.find( id );
    },

    communications: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.communication.findAll({ pageSize, after });
    },
    //////////////////////////
    // Employment
    //////////////////////////
    employment: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.employment.find( id );
    },

    employments: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.employment.findAll({ pageSize, after });
    },
    //////////////////////////
    // OnboardingTask
    //////////////////////////
    onboardingTask: async (
        _ : ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.onboardingTask.find( id );
    },

    onboardingTasks: async (
        _ : ResolverParent,
        { pageSize = 25, after }: PaginationOptions,
        { backend }: ResolverContext ) =>
    {
        return await backend.onboardingTask.findAll({ pageSize, after });
    },
},

Mutation: {

//////////////////////////
// Organization
//////////////////////////
    addOrganization: async (
        _: ResolverParent,
        args : Organization,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.add( args );
    },

    updateOrganization: async (
        _: ResolverParent,
        args : Organization,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.update( args );
    },

    removeOrganization: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.remove( id );
    },
//////////////////////////
// Department
//////////////////////////
    addDepartment: async (
        _: ResolverParent,
        args : Department,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.add( args );
    },

    updateDepartment: async (
        _: ResolverParent,
        args : Department,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.update( args );
    },

    removeDepartment: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.department.remove( id );
    },
//////////////////////////
// Recruiter
//////////////////////////
    addRecruiter: async (
        _: ResolverParent,
        args : Recruiter,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.add( args );
    },

    updateRecruiter: async (
        _: ResolverParent,
        args : Recruiter,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.update( args );
    },

    removeRecruiter: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.remove( id );
    },
//////////////////////////
// HiringManager
//////////////////////////
    addHiringManager: async (
        _: ResolverParent,
        args : HiringManager,
        { backend }: ResolverContext ) =>
    {
        return await backend.hiringManager.add( args );
    },

    updateHiringManager: async (
        _: ResolverParent,
        args : HiringManager,
        { backend }: ResolverContext ) =>
    {
        return await backend.hiringManager.update( args );
    },

    removeHiringManager: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.hiringManager.remove( id );
    },
//////////////////////////
// Employee
//////////////////////////
    addEmployee: async (
        _: ResolverParent,
        args : Employee,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.add( args );
    },

    updateEmployee: async (
        _: ResolverParent,
        args : Employee,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.update( args );
    },

    removeEmployee: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.remove( id );
    },
//////////////////////////
// Agency
//////////////////////////
    addAgency: async (
        _: ResolverParent,
        args : Agency,
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.add( args );
    },

    updateAgency: async (
        _: ResolverParent,
        args : Agency,
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.update( args );
    },

    removeAgency: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.remove( id );
    },
//////////////////////////
// AgencyRecruiter
//////////////////////////
    addAgencyRecruiter: async (
        _: ResolverParent,
        args : AgencyRecruiter,
        { backend }: ResolverContext ) =>
    {
        return await backend.agencyRecruiter.add( args );
    },

    updateAgencyRecruiter: async (
        _: ResolverParent,
        args : AgencyRecruiter,
        { backend }: ResolverContext ) =>
    {
        return await backend.agencyRecruiter.update( args );
    },

    removeAgencyRecruiter: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.agencyRecruiter.remove( id );
    },
//////////////////////////
// VendorAgreement
//////////////////////////
    addVendorAgreement: async (
        _: ResolverParent,
        args : VendorAgreement,
        { backend }: ResolverContext ) =>
    {
        return await backend.vendorAgreement.add( args );
    },

    updateVendorAgreement: async (
        _: ResolverParent,
        args : VendorAgreement,
        { backend }: ResolverContext ) =>
    {
        return await backend.vendorAgreement.update( args );
    },

    removeVendorAgreement: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.vendorAgreement.remove( id );
    },
//////////////////////////
// SourcingChannel
//////////////////////////
    addSourcingChannel: async (
        _: ResolverParent,
        args : SourcingChannel,
        { backend }: ResolverContext ) =>
    {
        return await backend.sourcingChannel.add( args );
    },

    updateSourcingChannel: async (
        _: ResolverParent,
        args : SourcingChannel,
        { backend }: ResolverContext ) =>
    {
        return await backend.sourcingChannel.update( args );
    },

    removeSourcingChannel: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.sourcingChannel.remove( id );
    },
//////////////////////////
// JobRequisition
//////////////////////////
    addJobRequisition: async (
        _: ResolverParent,
        args : JobRequisition,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.add( args );
    },

    updateJobRequisition: async (
        _: ResolverParent,
        args : JobRequisition,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.update( args );
    },

    removeJobRequisition: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.remove( id );
    },
//////////////////////////
// JobPosting
//////////////////////////
    addJobPosting: async (
        _: ResolverParent,
        args : JobPosting,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobPosting.add( args );
    },

    updateJobPosting: async (
        _: ResolverParent,
        args : JobPosting,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobPosting.update( args );
    },

    removeJobPosting: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.jobPosting.remove( id );
    },
//////////////////////////
// Candidate
//////////////////////////
    addCandidate: async (
        _: ResolverParent,
        args : Candidate,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.add( args );
    },

    updateCandidate: async (
        _: ResolverParent,
        args : Candidate,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.update( args );
    },

    removeCandidate: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.remove( id );
    },
//////////////////////////
// Resume
//////////////////////////
    addResume: async (
        _: ResolverParent,
        args : Resume,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.add( args );
    },

    updateResume: async (
        _: ResolverParent,
        args : Resume,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.update( args );
    },

    removeResume: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.remove( id );
    },
//////////////////////////
// WorkExperience
//////////////////////////
    addWorkExperience: async (
        _: ResolverParent,
        args : WorkExperience,
        { backend }: ResolverContext ) =>
    {
        return await backend.workExperience.add( args );
    },

    updateWorkExperience: async (
        _: ResolverParent,
        args : WorkExperience,
        { backend }: ResolverContext ) =>
    {
        return await backend.workExperience.update( args );
    },

    removeWorkExperience: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.workExperience.remove( id );
    },
//////////////////////////
// Education
//////////////////////////
    addEducation: async (
        _: ResolverParent,
        args : Education,
        { backend }: ResolverContext ) =>
    {
        return await backend.education.add( args );
    },

    updateEducation: async (
        _: ResolverParent,
        args : Education,
        { backend }: ResolverContext ) =>
    {
        return await backend.education.update( args );
    },

    removeEducation: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.education.remove( id );
    },
//////////////////////////
// Certification
//////////////////////////
    addCertification: async (
        _: ResolverParent,
        args : Certification,
        { backend }: ResolverContext ) =>
    {
        return await backend.certification.add( args );
    },

    updateCertification: async (
        _: ResolverParent,
        args : Certification,
        { backend }: ResolverContext ) =>
    {
        return await backend.certification.update( args );
    },

    removeCertification: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.certification.remove( id );
    },
//////////////////////////
// Skill
//////////////////////////
    addSkill: async (
        _: ResolverParent,
        args : Skill,
        { backend }: ResolverContext ) =>
    {
        return await backend.skill.add( args );
    },

    updateSkill: async (
        _: ResolverParent,
        args : Skill,
        { backend }: ResolverContext ) =>
    {
        return await backend.skill.update( args );
    },

    removeSkill: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.skill.remove( id );
    },
//////////////////////////
// Application
//////////////////////////
    addApplication: async (
        _: ResolverParent,
        args : Application,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.add( args );
    },

    updateApplication: async (
        _: ResolverParent,
        args : Application,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.update( args );
    },

    removeApplication: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.application.remove( id );
    },
//////////////////////////
// ApplicationStageHistory
//////////////////////////
    addApplicationStageHistory: async (
        _: ResolverParent,
        args : ApplicationStageHistory,
        { backend }: ResolverContext ) =>
    {
        return await backend.applicationStageHistory.add( args );
    },

    updateApplicationStageHistory: async (
        _: ResolverParent,
        args : ApplicationStageHistory,
        { backend }: ResolverContext ) =>
    {
        return await backend.applicationStageHistory.update( args );
    },

    removeApplicationStageHistory: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.applicationStageHistory.remove( id );
    },
//////////////////////////
// Interview
//////////////////////////
    addInterview: async (
        _: ResolverParent,
        args : Interview,
        { backend }: ResolverContext ) =>
    {
        return await backend.interview.add( args );
    },

    updateInterview: async (
        _: ResolverParent,
        args : Interview,
        { backend }: ResolverContext ) =>
    {
        return await backend.interview.update( args );
    },

    removeInterview: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.interview.remove( id );
    },
//////////////////////////
// InterviewFeedback
//////////////////////////
    addInterviewFeedback: async (
        _: ResolverParent,
        args : InterviewFeedback,
        { backend }: ResolverContext ) =>
    {
        return await backend.interviewFeedback.add( args );
    },

    updateInterviewFeedback: async (
        _: ResolverParent,
        args : InterviewFeedback,
        { backend }: ResolverContext ) =>
    {
        return await backend.interviewFeedback.update( args );
    },

    removeInterviewFeedback: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.interviewFeedback.remove( id );
    },
//////////////////////////
// Assessment
//////////////////////////
    addAssessment: async (
        _: ResolverParent,
        args : Assessment,
        { backend }: ResolverContext ) =>
    {
        return await backend.assessment.add( args );
    },

    updateAssessment: async (
        _: ResolverParent,
        args : Assessment,
        { backend }: ResolverContext ) =>
    {
        return await backend.assessment.update( args );
    },

    removeAssessment: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.assessment.remove( id );
    },
//////////////////////////
// Offer
//////////////////////////
    addOffer: async (
        _: ResolverParent,
        args : Offer,
        { backend }: ResolverContext ) =>
    {
        return await backend.offer.add( args );
    },

    updateOffer: async (
        _: ResolverParent,
        args : Offer,
        { backend }: ResolverContext ) =>
    {
        return await backend.offer.update( args );
    },

    removeOffer: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.offer.remove( id );
    },
//////////////////////////
// OfferApproval
//////////////////////////
    addOfferApproval: async (
        _: ResolverParent,
        args : OfferApproval,
        { backend }: ResolverContext ) =>
    {
        return await backend.offerApproval.add( args );
    },

    updateOfferApproval: async (
        _: ResolverParent,
        args : OfferApproval,
        { backend }: ResolverContext ) =>
    {
        return await backend.offerApproval.update( args );
    },

    removeOfferApproval: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.offerApproval.remove( id );
    },
//////////////////////////
// BackgroundCheck
//////////////////////////
    addBackgroundCheck: async (
        _: ResolverParent,
        args : BackgroundCheck,
        { backend }: ResolverContext ) =>
    {
        return await backend.backgroundCheck.add( args );
    },

    updateBackgroundCheck: async (
        _: ResolverParent,
        args : BackgroundCheck,
        { backend }: ResolverContext ) =>
    {
        return await backend.backgroundCheck.update( args );
    },

    removeBackgroundCheck: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.backgroundCheck.remove( id );
    },
//////////////////////////
// Referral
//////////////////////////
    addReferral: async (
        _: ResolverParent,
        args : Referral,
        { backend }: ResolverContext ) =>
    {
        return await backend.referral.add( args );
    },

    updateReferral: async (
        _: ResolverParent,
        args : Referral,
        { backend }: ResolverContext ) =>
    {
        return await backend.referral.update( args );
    },

    removeReferral: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.referral.remove( id );
    },
//////////////////////////
// Communication
//////////////////////////
    addCommunication: async (
        _: ResolverParent,
        args : Communication,
        { backend }: ResolverContext ) =>
    {
        return await backend.communication.add( args );
    },

    updateCommunication: async (
        _: ResolverParent,
        args : Communication,
        { backend }: ResolverContext ) =>
    {
        return await backend.communication.update( args );
    },

    removeCommunication: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.communication.remove( id );
    },
//////////////////////////
// Employment
//////////////////////////
    addEmployment: async (
        _: ResolverParent,
        args : Employment,
        { backend }: ResolverContext ) =>
    {
        return await backend.employment.add( args );
    },

    updateEmployment: async (
        _: ResolverParent,
        args : Employment,
        { backend }: ResolverContext ) =>
    {
        return await backend.employment.update( args );
    },

    removeEmployment: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.employment.remove( id );
    },
//////////////////////////
// OnboardingTask
//////////////////////////
    addOnboardingTask: async (
        _: ResolverParent,
        args : OnboardingTask,
        { backend }: ResolverContext ) =>
    {
        return await backend.onboardingTask.add( args );
    },

    updateOnboardingTask: async (
        _: ResolverParent,
        args : OnboardingTask,
        { backend }: ResolverContext ) =>
    {
        return await backend.onboardingTask.update( args );
    },

    removeOnboardingTask: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext ) =>
    {
        return await backend.onboardingTask.remove( id );
    },
},
Organization: {
    departments: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.getDepartments(parentId);
    },

    addToDepartments: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.addToDepartments(parentId,childIds);
    },

    removeFromDepartments: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.removeFromDepartments(parentId,childIds);
    },
    recruiters: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.getRecruiters(parentId);
    },

    addToRecruiters: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.addToRecruiters(parentId,childIds);
    },

    removeFromRecruiters: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.removeFromRecruiters(parentId,childIds);
    },
    hiringManagers: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.getHiringManagers(parentId);
    },

    addToHiringManagers: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.addToHiringManagers(parentId,childIds);
    },

    removeFromHiringManagers: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.removeFromHiringManagers(parentId,childIds);
    },
    sourcingChannels: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.getSourcingChannels(parentId);
    },

    addToSourcingChannels: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.addToSourcingChannels(parentId,childIds);
    },

    removeFromSourcingChannels: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.removeFromSourcingChannels(parentId,childIds);
    },
    vendorAgreements: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.getVendorAgreements(parentId);
    },

    addToVendorAgreements: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.addToVendorAgreements(parentId,childIds);
    },

    removeFromVendorAgreements: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.removeFromVendorAgreements(parentId,childIds);
    },
    jobRequisitions: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.getJobRequisitions(parentId);
    },

    addToJobRequisitions: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.addToJobRequisitions(parentId,childIds);
    },

    removeFromJobRequisitions: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.organization.removeFromJobRequisitions(parentId,childIds);
    },
},
Department: {
    organization: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.department.getOrganization(id);
    },

    assignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.assignOrganization(parentId,childId);
    },

    unassignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.department.unassignOrganization(parentId,childId);
    },
    hiringManagers: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.getHiringManagers(parentId);
    },

    addToHiringManagers: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.addToHiringManagers(parentId,childIds);
    },

    removeFromHiringManagers: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.removeFromHiringManagers(parentId,childIds);
    },
    recruiters: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.getRecruiters(parentId);
    },

    addToRecruiters: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.addToRecruiters(parentId,childIds);
    },

    removeFromRecruiters: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.removeFromRecruiters(parentId,childIds);
    },
    employees: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.getEmployees(parentId);
    },

    addToEmployees: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.addToEmployees(parentId,childIds);
    },

    removeFromEmployees: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.removeFromEmployees(parentId,childIds);
    },
    jobRequisitions: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.getJobRequisitions(parentId);
    },

    addToJobRequisitions: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.addToJobRequisitions(parentId,childIds);
    },

    removeFromJobRequisitions: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.department.removeFromJobRequisitions(parentId,childIds);
    },
},
Recruiter: {
    organization: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.recruiter.getOrganization(id);
    },

    assignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.assignOrganization(parentId,childId);
    },

    unassignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.recruiter.unassignOrganization(parentId,childId);
    },
    department: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.recruiter.getDepartment(id);
    },

    assignDepartment: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.assignDepartment(parentId,childId);
    },

    unassignDepartment: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.recruiter.unassignDepartment(parentId,childId);
    },
    managedRequisitions: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.getManagedRequisitions(parentId);
    },

    addToManagedRequisitions: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.addToManagedRequisitions(parentId,childIds);
    },

    removeFromManagedRequisitions: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.removeFromManagedRequisitions(parentId,childIds);
    },
    ownedApplications: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.getOwnedApplications(parentId);
    },

    addToOwnedApplications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.addToOwnedApplications(parentId,childIds);
    },

    removeFromOwnedApplications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.removeFromOwnedApplications(parentId,childIds);
    },
    communications: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.getCommunications(parentId);
    },

    addToCommunications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.addToCommunications(parentId,childIds);
    },

    removeFromCommunications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.recruiter.removeFromCommunications(parentId,childIds);
    },
},
HiringManager: {
    organization: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.hiringManager.getOrganization(id);
    },

    assignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.hiringManager.assignOrganization(parentId,childId);
    },

    unassignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.hiringManager.unassignOrganization(parentId,childId);
    },
    department: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.hiringManager.getDepartment(id);
    },

    assignDepartment: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.hiringManager.assignDepartment(parentId,childId);
    },

    unassignDepartment: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.hiringManager.unassignDepartment(parentId,childId);
    },
    jobRequisitions: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.hiringManager.getJobRequisitions(parentId);
    },

    addToJobRequisitions: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.hiringManager.addToJobRequisitions(parentId,childIds);
    },

    removeFromJobRequisitions: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.hiringManager.removeFromJobRequisitions(parentId,childIds);
    },
},
Employee: {
    organization: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.employee.getOrganization(id);
    },

    assignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.assignOrganization(parentId,childId);
    },

    unassignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.employee.unassignOrganization(parentId,childId);
    },
    department: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.employee.getDepartment(id);
    },

    assignDepartment: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.assignDepartment(parentId,childId);
    },

    unassignDepartment: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.employee.unassignDepartment(parentId,childId);
    },
    interviewFeedbacks: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.getInterviewFeedbacks(parentId);
    },

    addToInterviewFeedbacks: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.addToInterviewFeedbacks(parentId,childIds);
    },

    removeFromInterviewFeedbacks: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.removeFromInterviewFeedbacks(parentId,childIds);
    },
    referralsMade: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.getReferralsMade(parentId);
    },

    addToReferralsMade: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.addToReferralsMade(parentId,childIds);
    },

    removeFromReferralsMade: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.removeFromReferralsMade(parentId,childIds);
    },
    offerApprovals: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.getOfferApprovals(parentId);
    },

    addToOfferApprovals: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.addToOfferApprovals(parentId,childIds);
    },

    removeFromOfferApprovals: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.employee.removeFromOfferApprovals(parentId,childIds);
    },
},
Agency: {
    recruiters: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.getRecruiters(parentId);
    },

    addToRecruiters: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.addToRecruiters(parentId,childIds);
    },

    removeFromRecruiters: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.removeFromRecruiters(parentId,childIds);
    },
    vendorAgreements: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.getVendorAgreements(parentId);
    },

    addToVendorAgreements: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.addToVendorAgreements(parentId,childIds);
    },

    removeFromVendorAgreements: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.removeFromVendorAgreements(parentId,childIds);
    },
    backgroundChecks: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.getBackgroundChecks(parentId);
    },

    addToBackgroundChecks: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.addToBackgroundChecks(parentId,childIds);
    },

    removeFromBackgroundChecks: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.agency.removeFromBackgroundChecks(parentId,childIds);
    },
},
AgencyRecruiter: {
    agency: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.agencyRecruiter.getAgency(id);
    },

    assignAgency: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.agencyRecruiter.assignAgency(parentId,childId);
    },

    unassignAgency: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.agencyRecruiter.unassignAgency(parentId,childId);
    },
    submittedApplications: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.agencyRecruiter.getSubmittedApplications(parentId);
    },

    addToSubmittedApplications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.agencyRecruiter.addToSubmittedApplications(parentId,childIds);
    },

    removeFromSubmittedApplications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.agencyRecruiter.removeFromSubmittedApplications(parentId,childIds);
    },
    referrals: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.agencyRecruiter.getReferrals(parentId);
    },

    addToReferrals: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.agencyRecruiter.addToReferrals(parentId,childIds);
    },

    removeFromReferrals: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.agencyRecruiter.removeFromReferrals(parentId,childIds);
    },
},
VendorAgreement: {
    organization: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.vendorAgreement.getOrganization(id);
    },

    assignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.vendorAgreement.assignOrganization(parentId,childId);
    },

    unassignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.vendorAgreement.unassignOrganization(parentId,childId);
    },
    agency: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.vendorAgreement.getAgency(id);
    },

    assignAgency: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.vendorAgreement.assignAgency(parentId,childId);
    },

    unassignAgency: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.vendorAgreement.unassignAgency(parentId,childId);
    },
},
SourcingChannel: {
    organization: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.sourcingChannel.getOrganization(id);
    },

    assignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.sourcingChannel.assignOrganization(parentId,childId);
    },

    unassignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.sourcingChannel.unassignOrganization(parentId,childId);
    },
    jobPostings: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.sourcingChannel.getJobPostings(parentId);
    },

    addToJobPostings: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.sourcingChannel.addToJobPostings(parentId,childIds);
    },

    removeFromJobPostings: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.sourcingChannel.removeFromJobPostings(parentId,childIds);
    },
},
JobRequisition: {
    organization: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.jobRequisition.getOrganization(id);
    },

    assignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.assignOrganization(parentId,childId);
    },

    unassignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.jobRequisition.unassignOrganization(parentId,childId);
    },
    department: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.jobRequisition.getDepartment(id);
    },

    assignDepartment: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.assignDepartment(parentId,childId);
    },

    unassignDepartment: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.jobRequisition.unassignDepartment(parentId,childId);
    },
    hiringManager: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.jobRequisition.getHiringManager(id);
    },

    assignHiringManager: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.assignHiringManager(parentId,childId);
    },

    unassignHiringManager: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.jobRequisition.unassignHiringManager(parentId,childId);
    },
    recruiter: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.jobRequisition.getRecruiter(id);
    },

    assignRecruiter: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.assignRecruiter(parentId,childId);
    },

    unassignRecruiter: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.jobRequisition.unassignRecruiter(parentId,childId);
    },
    jobPostings: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.getJobPostings(parentId);
    },

    addToJobPostings: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.addToJobPostings(parentId,childIds);
    },

    removeFromJobPostings: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.removeFromJobPostings(parentId,childIds);
    },
    applications: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.getApplications(parentId);
    },

    addToApplications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.addToApplications(parentId,childIds);
    },

    removeFromApplications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobRequisition.removeFromApplications(parentId,childIds);
    },
},
JobPosting: {
    requisition: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.jobPosting.getRequisition(id);
    },

    assignRequisition: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobPosting.assignRequisition(parentId,childId);
    },

    unassignRequisition: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.jobPosting.unassignRequisition(parentId,childId);
    },
    channels: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobPosting.getChannels(parentId);
    },

    addToChannels: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobPosting.addToChannels(parentId,childIds);
    },

    removeFromChannels: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobPosting.removeFromChannels(parentId,childIds);
    },
    applications: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobPosting.getApplications(parentId);
    },

    addToApplications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobPosting.addToApplications(parentId,childIds);
    },

    removeFromApplications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.jobPosting.removeFromApplications(parentId,childIds);
    },
},
Candidate: {
    applications: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.getApplications(parentId);
    },

    addToApplications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.addToApplications(parentId,childIds);
    },

    removeFromApplications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.removeFromApplications(parentId,childIds);
    },
    resumes: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.getResumes(parentId);
    },

    addToResumes: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.addToResumes(parentId,childIds);
    },

    removeFromResumes: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.removeFromResumes(parentId,childIds);
    },
    referrals: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.getReferrals(parentId);
    },

    addToReferrals: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.addToReferrals(parentId,childIds);
    },

    removeFromReferrals: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.removeFromReferrals(parentId,childIds);
    },
    communications: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.getCommunications(parentId);
    },

    addToCommunications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.addToCommunications(parentId,childIds);
    },

    removeFromCommunications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.candidate.removeFromCommunications(parentId,childIds);
    },
},
Resume: {
    candidate: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.resume.getCandidate(id);
    },

    assignCandidate: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.assignCandidate(parentId,childId);
    },

    unassignCandidate: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.resume.unassignCandidate(parentId,childId);
    },
    experiences: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.getExperiences(parentId);
    },

    addToExperiences: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.addToExperiences(parentId,childIds);
    },

    removeFromExperiences: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.removeFromExperiences(parentId,childIds);
    },
    educations: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.getEducations(parentId);
    },

    addToEducations: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.addToEducations(parentId,childIds);
    },

    removeFromEducations: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.removeFromEducations(parentId,childIds);
    },
    certifications: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.getCertifications(parentId);
    },

    addToCertifications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.addToCertifications(parentId,childIds);
    },

    removeFromCertifications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.removeFromCertifications(parentId,childIds);
    },
    skills: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.getSkills(parentId);
    },

    addToSkills: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.addToSkills(parentId,childIds);
    },

    removeFromSkills: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.resume.removeFromSkills(parentId,childIds);
    },
},
WorkExperience: {
    resume: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.workExperience.getResume(id);
    },

    assignResume: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.workExperience.assignResume(parentId,childId);
    },

    unassignResume: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.workExperience.unassignResume(parentId,childId);
    },
},
Education: {
    resume: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.education.getResume(id);
    },

    assignResume: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.education.assignResume(parentId,childId);
    },

    unassignResume: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.education.unassignResume(parentId,childId);
    },
},
Certification: {
    resume: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.certification.getResume(id);
    },

    assignResume: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.certification.assignResume(parentId,childId);
    },

    unassignResume: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.certification.unassignResume(parentId,childId);
    },
},
Skill: {
    resumes: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.skill.getResumes(parentId);
    },

    addToResumes: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.skill.addToResumes(parentId,childIds);
    },

    removeFromResumes: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.skill.removeFromResumes(parentId,childIds);
    },
},
Application: {
    candidate: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.application.getCandidate(id);
    },

    assignCandidate: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.assignCandidate(parentId,childId);
    },

    unassignCandidate: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.application.unassignCandidate(parentId,childId);
    },
    requisition: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.application.getRequisition(id);
    },

    assignRequisition: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.assignRequisition(parentId,childId);
    },

    unassignRequisition: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.application.unassignRequisition(parentId,childId);
    },
    jobPosting: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.application.getJobPosting(id);
    },

    assignJobPosting: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.assignJobPosting(parentId,childId);
    },

    unassignJobPosting: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.application.unassignJobPosting(parentId,childId);
    },
    recruiter: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.application.getRecruiter(id);
    },

    assignRecruiter: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.assignRecruiter(parentId,childId);
    },

    unassignRecruiter: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.application.unassignRecruiter(parentId,childId);
    },
    agencyRecruiter: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.application.getAgencyRecruiter(id);
    },

    assignAgencyRecruiter: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.assignAgencyRecruiter(parentId,childId);
    },

    unassignAgencyRecruiter: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.application.unassignAgencyRecruiter(parentId,childId);
    },
    resume: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.application.getResume(id);
    },

    assignResume: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.assignResume(parentId,childId);
    },

    unassignResume: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.application.unassignResume(parentId,childId);
    },
    offer: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.application.getOffer(id);
    },

    assignOffer: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.assignOffer(parentId,childId);
    },

    unassignOffer: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.application.unassignOffer(parentId,childId);
    },
    interviews: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.getInterviews(parentId);
    },

    addToInterviews: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.addToInterviews(parentId,childIds);
    },

    removeFromInterviews: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.removeFromInterviews(parentId,childIds);
    },
    assessments: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.getAssessments(parentId);
    },

    addToAssessments: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.addToAssessments(parentId,childIds);
    },

    removeFromAssessments: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.removeFromAssessments(parentId,childIds);
    },
    backgroundChecks: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.getBackgroundChecks(parentId);
    },

    addToBackgroundChecks: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.addToBackgroundChecks(parentId,childIds);
    },

    removeFromBackgroundChecks: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.removeFromBackgroundChecks(parentId,childIds);
    },
    stageHistory: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.getStageHistory(parentId);
    },

    addToStageHistory: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.addToStageHistory(parentId,childIds);
    },

    removeFromStageHistory: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.removeFromStageHistory(parentId,childIds);
    },
    communications: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.getCommunications(parentId);
    },

    addToCommunications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.addToCommunications(parentId,childIds);
    },

    removeFromCommunications: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.application.removeFromCommunications(parentId,childIds);
    },
},
ApplicationStageHistory: {
    application: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.applicationStageHistory.getApplication(id);
    },

    assignApplication: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.applicationStageHistory.assignApplication(parentId,childId);
    },

    unassignApplication: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.applicationStageHistory.unassignApplication(parentId,childId);
    },
},
Interview: {
    application: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.interview.getApplication(id);
    },

    assignApplication: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.interview.assignApplication(parentId,childId);
    },

    unassignApplication: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.interview.unassignApplication(parentId,childId);
    },
    interviewers: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.interview.getInterviewers(parentId);
    },

    addToInterviewers: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.interview.addToInterviewers(parentId,childIds);
    },

    removeFromInterviewers: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.interview.removeFromInterviewers(parentId,childIds);
    },
    feedback: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.interview.getFeedback(parentId);
    },

    addToFeedback: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.interview.addToFeedback(parentId,childIds);
    },

    removeFromFeedback: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.interview.removeFromFeedback(parentId,childIds);
    },
},
InterviewFeedback: {
    interview: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.interviewFeedback.getInterview(id);
    },

    assignInterview: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.interviewFeedback.assignInterview(parentId,childId);
    },

    unassignInterview: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.interviewFeedback.unassignInterview(parentId,childId);
    },
    interviewer: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.interviewFeedback.getInterviewer(id);
    },

    assignInterviewer: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.interviewFeedback.assignInterviewer(parentId,childId);
    },

    unassignInterviewer: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.interviewFeedback.unassignInterviewer(parentId,childId);
    },
},
Assessment: {
    application: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.assessment.getApplication(id);
    },

    assignApplication: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.assessment.assignApplication(parentId,childId);
    },

    unassignApplication: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.assessment.unassignApplication(parentId,childId);
    },
},
Offer: {
    application: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.offer.getApplication(id);
    },

    assignApplication: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.offer.assignApplication(parentId,childId);
    },

    unassignApplication: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.offer.unassignApplication(parentId,childId);
    },
    approvals: async (
        _: ResolverParent,
        { parentId }: ParentIdentifier,
        { backend }: ResolverContext ) =>
    {
        return await backend.offer.getApprovals(parentId);
    },

    addToApprovals: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.offer.addToApprovals(parentId,childIds);
    },

    removeFromApprovals: async (
        _: ResolverParent,
        { parentId, childIds }: ParentChildrenIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.offer.removeFromApprovals(parentId,childIds);
    },
},
OfferApproval: {
    offer: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.offerApproval.getOffer(id);
    },

    assignOffer: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.offerApproval.assignOffer(parentId,childId);
    },

    unassignOffer: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.offerApproval.unassignOffer(parentId,childId);
    },
    approver: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.offerApproval.getApprover(id);
    },

    assignApprover: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.offerApproval.assignApprover(parentId,childId);
    },

    unassignApprover: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.offerApproval.unassignApprover(parentId,childId);
    },
},
BackgroundCheck: {
    application: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.backgroundCheck.getApplication(id);
    },

    assignApplication: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.backgroundCheck.assignApplication(parentId,childId);
    },

    unassignApplication: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.backgroundCheck.unassignApplication(parentId,childId);
    },
    agency: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.backgroundCheck.getAgency(id);
    },

    assignAgency: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.backgroundCheck.assignAgency(parentId,childId);
    },

    unassignAgency: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.backgroundCheck.unassignAgency(parentId,childId);
    },
},
Referral: {
    candidate: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.referral.getCandidate(id);
    },

    assignCandidate: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.referral.assignCandidate(parentId,childId);
    },

    unassignCandidate: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.referral.unassignCandidate(parentId,childId);
    },
    referrerEmployee: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.referral.getReferrerEmployee(id);
    },

    assignReferrerEmployee: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.referral.assignReferrerEmployee(parentId,childId);
    },

    unassignReferrerEmployee: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.referral.unassignReferrerEmployee(parentId,childId);
    },
    referrerAgencyRecruiter: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.referral.getReferrerAgencyRecruiter(id);
    },

    assignReferrerAgencyRecruiter: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.referral.assignReferrerAgencyRecruiter(parentId,childId);
    },

    unassignReferrerAgencyRecruiter: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.referral.unassignReferrerAgencyRecruiter(parentId,childId);
    },
},
Communication: {
    application: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.communication.getApplication(id);
    },

    assignApplication: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.communication.assignApplication(parentId,childId);
    },

    unassignApplication: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.communication.unassignApplication(parentId,childId);
    },
    senderRecruiter: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.communication.getSenderRecruiter(id);
    },

    assignSenderRecruiter: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.communication.assignSenderRecruiter(parentId,childId);
    },

    unassignSenderRecruiter: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.communication.unassignSenderRecruiter(parentId,childId);
    },
    recipientCandidate: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.communication.getRecipientCandidate(id);
    },

    assignRecipientCandidate: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.communication.assignRecipientCandidate(parentId,childId);
    },

    unassignRecipientCandidate: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.communication.unassignRecipientCandidate(parentId,childId);
    },
},
Employment: {
    offer: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.employment.getOffer(id);
    },

    assignOffer: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.employment.assignOffer(parentId,childId);
    },

    unassignOffer: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.employment.unassignOffer(parentId,childId);
    },
    candidate: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.employment.getCandidate(id);
    },

    assignCandidate: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.employment.assignCandidate(parentId,childId);
    },

    unassignCandidate: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.employment.unassignCandidate(parentId,childId);
    },
    organization: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.employment.getOrganization(id);
    },

    assignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.employment.assignOrganization(parentId,childId);
    },

    unassignOrganization: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.employment.unassignOrganization(parentId,childId);
    },
    department: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.employment.getDepartment(id);
    },

    assignDepartment: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.employment.assignDepartment(parentId,childId);
    },

    unassignDepartment: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.employment.unassignDepartment(parentId,childId);
    },
},
OnboardingTask: {
    employment: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.onboardingTask.getEmployment(id);
    },

    assignEmployment: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.onboardingTask.assignEmployment(parentId,childId);
    },

    unassignEmployment: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.onboardingTask.unassignEmployment(parentId,childId);
    },
    assigneeCandidate: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.onboardingTask.getAssigneeCandidate(id);
    },

    assignAssigneeCandidate: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.onboardingTask.assignAssigneeCandidate(parentId,childId);
    },

    unassignAssigneeCandidate: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.onboardingTask.unassignAssigneeCandidate(parentId,childId);
    },
    assigneeRecruiter: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.onboardingTask.getAssigneeRecruiter(id);
    },

    assignAssigneeRecruiter: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.onboardingTask.assignAssigneeRecruiter(parentId,childId);
    },

    unassignAssigneeRecruiter: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.onboardingTask.unassignAssigneeRecruiter(parentId,childId);
    },
    relatedOffer: async (
        _: ResolverParent,
        { id }: { id: string },
        { backend }: ResolverContext) =>
    {
        return await backend.onboardingTask.getRelatedOffer(id);
    },

    assignRelatedOffer: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext ) =>
    {
        return await backend.onboardingTask.assignRelatedOffer(parentId,childId);
    },

    unassignRelatedOffer: async (
        _: ResolverParent,
        { parentId, childId }: ParentChildIdentifiers,
        { backend }: ResolverContext) =>
    {
        return await backend.onboardingTask.unassignRelatedOffer(parentId,childId);
    },
},
};